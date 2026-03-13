package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.domain.dto.report.DataOverViewQueryDTO;
import com.sky.domain.entity.OrderDetail;
import com.sky.domain.entity.Orders;
import com.sky.domain.entity.User;
import com.sky.domain.vo.report.OrdersStatisticsVO;
import com.sky.domain.vo.report.Top10StatisticVO;
import com.sky.domain.vo.report.TurnoverStatisticVO;
import com.sky.domain.vo.report.UserStatisticVO;
import com.sky.domain.vo.workspace.BusinessVO;
import com.sky.mapper.OrderDetailMapper;
import com.sky.mapper.OrdersMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.ReportService;
import com.sky.service.WorkSpaceService;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ReportServiceImpl implements ReportService {

    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private OrderDetailMapper orderDetailMapper;
    @Resource
    private UserMapper userMapper;
    @Resource
    private WorkSpaceService workSpaceServiceImpl;

    /**
     * top10
     *
     * @param dto
     * @return
     */
    @Override
    public Top10StatisticVO top10(DataOverViewQueryDTO dto) {

        HashMap<String, Integer> hashMap = new HashMap<>();//各菜品出现次数
        //查询出日期范围内已结算的订单
        List<Long> ordersIdList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                        .select(Orders::getId)
                        .between(Orders::getCheckoutTime, LocalDateTime.of(dto.begin(), LocalTime.MIN), LocalDateTime.of(dto.end(), LocalTime.MAX)))
                //流式映射操作，只留下全是id的列表
                .stream()
                .map(Orders::getId)
                .collect(Collectors.toList());
        if (ObjectUtils.isEmpty(ordersIdList)) {//如果日期内没有订单，返回全零列表
            List<LocalDate> dateList = generateLocalDateList(dto.begin(), dto.end());
            List<Integer> zeroList = dateList.stream().map(date -> 0).toList();
            String str = StringUtils.join(zeroList, ",");
            return new Top10StatisticVO(str, str);
        }
        List<OrderDetail> orderDetailList = orderDetailMapper.selectList(Wrappers.lambdaQuery(OrderDetail.class)
                .select(OrderDetail::getId, OrderDetail::getName)
                .in(OrderDetail::getOrderId, ordersIdList));//用in查询日期内已结算的订单明细
        //计算出现次数，存入hashmap
        orderDetailList.forEach(orderDetail -> {
            String name = orderDetail.getName();
            Integer count = hashMap.get(name);
            if (ObjectUtils.isEmpty(count)) {
                hashMap.put(name, 1);
            } else {
                hashMap.replace(name, ++count);
            }
        });
        //对map排序
        List<Map.Entry<String, Integer>> entryList = new ArrayList<>(hashMap.entrySet());
        entryList.sort(((o1, o2) -> {
            return o2.getValue() - o1.getValue();
        }));
        //整理成vo
        StringBuilder nameList = new StringBuilder();
        StringBuilder numberList = new StringBuilder();
        for (int i = 0; i < entryList.size(); i++) {
            Map.Entry<String, Integer> entry = entryList.get(i);
            nameList.append(entry.getKey());
            numberList.append(entry.getValue());
            if (i != entryList.size() - 1) {
                nameList.append(",");
                numberList.append(",");
            }
        }
        Top10StatisticVO vo = new Top10StatisticVO();
        vo.setNameList(nameList.toString());
        vo.setNumberList(numberList.toString());
        return vo;
    }

    /**
     * 用户统计接口业务
     *
     * @param dto
     * @return
     */
    @Override
    public UserStatisticVO userStatistics(DataOverViewQueryDTO dto) {
        //查询user表
        Long initialTotalUserCount = userMapper.selectCount(Wrappers.lambdaQuery(User.class)
                .select(User::getId)
                .between(User::getCreateTime,
                        LocalDateTime.of(2000, 1, 1, 0, 0),
                        LocalDateTime.of(dto.begin().minusDays(1), LocalTime.MAX)));//截止到dto的起始日期前的用户总量
        List<User> userList = userMapper.selectList(Wrappers.lambdaQuery(User.class)
                .select(User::getId, User::getCreateTime)
                .between(User::getCreateTime, LocalDateTime.of(dto.begin(), LocalTime.MIN), LocalDateTime.of(dto.end(), LocalTime.MAX)));//日期范围内所有注册用户的数据
        //遍历日期范围的每一天，整理每一天的数据到各自的list中
        List<LocalDate> dateList = new ArrayList<>();
        List<Long> newUserList = new ArrayList<>();
        List<Long> totalUserList = new ArrayList<>();
        for (LocalDate localDate = dto.begin(); !localDate.equals(dto.end()); localDate = localDate.plusDays(1)) {
            LocalDateTime todayBegin = LocalDateTime.of(localDate, LocalTime.MIN);
            LocalDateTime todayEnd = LocalDateTime.of(localDate, LocalTime.MAX);
            long newUserCount = userList.stream()
                    .filter(user -> {
                        return user.getCreateTime().isAfter(todayBegin) && user.getCreateTime().isBefore(todayEnd);
                    })
                    .count();
            long totalUserCount = initialTotalUserCount + newUserCount;
            //将数据添加进list
            dateList.add(localDate);
            newUserList.add(newUserCount);
            totalUserList.add(totalUserCount);
            //将用户总量更新一下
            initialTotalUserCount = totalUserCount;
        }
        //vo
        UserStatisticVO vo = new UserStatisticVO();
        vo.setDateList(StringUtils.join(dateList, ','));
        vo.setNewUserList(StringUtils.join(newUserList, ','));
        vo.setTotalUserList(StringUtils.join(totalUserList, ','));
        return vo;
    }

    /**
     * 营业额接口业务具体实现
     *
     * @param dto
     * @return
     */
    @Override
    public TurnoverStatisticVO turnoverStatistics(DataOverViewQueryDTO dto) {
        List<LocalDate> dateList = generateLocalDateList(dto.begin(), dto.end());
        List<BigDecimal> turnoverList = new ArrayList<>();
        //查询数据
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)//查询正确的营业额数据
                .select(Orders::getAmount, Orders::getOrderTime, Orders::getStatus, Orders::getPayStatus)
                .between(Orders::getOrderTime,
                        LocalDateTime.of(dto.begin(), LocalTime.MIN),
                        LocalDateTime.of(dto.end(), LocalTime.MAX)));
        //处理数据-统计每一天的营业额做成turnoverlist
        for (LocalDate localDate : dateList) {
            LocalDateTime todayBegin = LocalDateTime.of(localDate, LocalTime.MIN);
            LocalDateTime todayEnd = LocalDateTime.of(localDate, LocalTime.MAX);
            BigDecimal todayTurnover = ordersList.stream()
                    .filter(orders -> orders.getOrderTime().isAfter(todayBegin) && orders.getOrderTime().isBefore(todayEnd))
                    .map(orders -> {
                        if (!orders.getStatus().equals(Orders.Status.COMPLETED)) {
                            return new BigDecimal(0);
                        } else if (!orders.getPayStatus().equals(1)) {//1代表已支付
                            return new BigDecimal(0);
                        } else {
                            return orders.getAmount();
                        }
                    })
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
            turnoverList.add(todayTurnover);
        }
        //vo
        TurnoverStatisticVO vo = new TurnoverStatisticVO();
        vo.setDateList(StringUtils.join(dateList, ','));
        vo.setTurnoverList(StringUtils.join(turnoverList, ','));
        return vo;
    }

    /**
     * 订单统计接口业务
     *
     * @param dto
     * @return
     */
    @Override
    public OrdersStatisticsVO ordersStatistics(DataOverViewQueryDTO dto) {
        List<LocalDate> dateList = generateLocalDateList(dto.begin(), dto.end());
        //查询订单数据
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getStatus, Orders::getPayStatus, Orders::getOrderTime)
                .between(Orders::getOrderTime, LocalDateTime.of(dto.begin(), LocalTime.MIN), LocalDateTime.of(dto.end(), LocalTime.MAX)));
        //处理数据-整理每一天的数据
        BigDecimal orderCompletionRate;//订单完成率
        Long totalOrderCount = (long) ordersList.size();//日期内总共订单数
        Long validOrderCount = 0L;//日期内总共有效订单数
        List<Long> orderCountList = new ArrayList<>();
        List<Long> validOrderCountList = new ArrayList<>();
        for (LocalDate localDate : dateList) {
            LocalDateTime todayBegin = LocalDateTime.of(localDate, LocalTime.MIN);
            LocalDateTime todayEnd = LocalDateTime.of(localDate, LocalTime.MAX);
            List<Orders> todayOrdersList = ordersList.stream()//过滤出当天的所有订单对象
                    .filter(orders -> orders.getOrderTime().isAfter(todayBegin) && orders.getOrderTime().isBefore(todayEnd))
                    .toList();
            //计算当天有效订单数
            long todayValidOrderCount = todayOrdersList.stream()
                    .filter(orders -> orders.getPayStatus().equals(Orders.PayStatus.PAID) && orders.getStatus().equals(Orders.Status.COMPLETED))
                    .count();
            validOrderCount += todayValidOrderCount;
            //添加当天总订单数
            orderCountList.add((long) todayOrdersList.size());
            //添加当天有效订单数
            validOrderCountList.add(todayValidOrderCount);
        }
        //计算完成率
        double rate = (totalOrderCount == 0) ? 0 : (validOrderCount / (double) totalOrderCount);
        orderCompletionRate = new BigDecimal(rate);
        orderCompletionRate = orderCompletionRate.setScale(2, RoundingMode.HALF_UP);
        //vo
        OrdersStatisticsVO vo = new OrdersStatisticsVO();
        vo.setDateList(StringUtils.join(dateList, ','));
        vo.setOrderCompletionRate(orderCompletionRate);
        vo.setOrderCountList(StringUtils.join(orderCountList, ','));
        vo.setTotalOrderCount(totalOrderCount);
        vo.setValidOrderCount(validOrderCount);
        vo.setValidOrderCountList(StringUtils.join(validOrderCountList, ','));
        return vo;
    }

    /**
     * 导出Excel报表接口业务
     *
     * @param response
     */
    @Override
    public void export(HttpServletResponse response) {
        //导出最近30天的报表数据
        //获取数据
        // 1.获取概览数据  日期	"	营业额"	"	有效订单"	订单完成率	平均客单价	新增用户数
        LocalDate startDate = LocalDateTime.now().minusDays(30).toLocalDate();
        LocalDate endDate = LocalDateTime.now().minusDays(1).toLocalDate();
//        LocalDate startDate = LocalDate.of(2024, 4, 27);//测试用
//        LocalDate endDate = LocalDate.of(2024, 5, 6);//测试用

        List<LocalDate> dateList = ReportServiceImpl.generateLocalDateList(startDate, endDate);
        List<BusinessVO> dataList = new ArrayList<>();//每一天的BusinessVO数据
        for (LocalDate localDate : dateList) {
            BusinessVO vo = workSpaceServiceImpl.businessData(localDate);
            dataList.add(vo);
        }
        System.out.println(dataList);
        // 2.获取30天内的营业额，订单完成率，新增用户数，有效订单，平均客单价
        BusinessVO dataOf30 = workSpaceServiceImpl.businessData(startDate, endDate);//30天内的BusinessVO数据
        System.out.println(dataOf30);
        //读取模板并填充数据
        try (InputStream in = this.getClass().getClassLoader().getResourceAsStream("template/运营数据报表模板.xlsx");
             XSSFWorkbook excel = new XSSFWorkbook(in)) {
            //打开第一页
            XSSFSheet sheet = excel.getSheetAt(0);
            // 1.填充第一个大横空 时间
            sheet.getRow(1).getCell(1)
                    .setCellValue("时间: " + startDate + "至" + endDate);
            // 2.填充概览数据
            XSSFRow row4 = sheet.getRow(3);
            row4.getCell(2).setCellValue(dataOf30.getTurnover().toString());//营业额
            row4.getCell(4).setCellValue(dataOf30.getOrderCompletionRate().toString());//订单完成率
            row4.getCell(6).setCellValue(dataOf30.getNewUsers());
            XSSFRow row5 = sheet.getRow(4);
            row5.getCell(2).setCellValue(dataOf30.getValidOrderCount());
            row5.getCell(4).setCellValue(dataOf30.getUnitPrice().toString());
            // 3.填充30天内每一天的明细数据
            for (int i = 0; i < dateList.size(); i++) {
                XSSFRow row = sheet.getRow(7 + i);
                row.getCell(1).setCellValue(dateList.get(i).toString());
                row.getCell(2).setCellValue(dataList.get(i).getTurnover().toString());
                row.getCell(3).setCellValue(dataList.get(i).getValidOrderCount().toString());
                row.getCell(4).setCellValue(dataList.get(i).getOrderCompletionRate().toString());
                row.getCell(5).setCellValue(dataList.get(i).getUnitPrice().toString());
                row.getCell(6).setCellValue(dataList.get(i).getNewUsers().toString());
            }
            // 最终的xlsx文件返回给客户端 --通过输出流将excel文件下载到客户端浏览器
            ServletOutputStream out = response.getOutputStream();
            excel.write(out);
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


    /**
     * 给定起始日期结束日期，生成有序日期列表
     *
     * @param begin 1
     * @param end   1
     * @return dateList
     */
    public static List<LocalDate> generateLocalDateList(LocalDate begin, LocalDate end) {
        ArrayList<LocalDate> dateList = new ArrayList<>();
        for (LocalDate localDate = begin; !localDate.equals(end.plusDays(1)); localDate = localDate.plusDays(1)) {
            dateList.add(localDate);
        }
        return dateList;
    }
}
