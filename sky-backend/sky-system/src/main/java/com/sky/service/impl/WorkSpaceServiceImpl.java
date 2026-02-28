package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.constant.StatusConstant;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Orders;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.User;
import com.sky.domain.vo.workspace.BusinessVO;
import com.sky.domain.vo.workspace.DishOverViewVO;
import com.sky.domain.vo.workspace.OrderOverViewVO;
import com.sky.domain.vo.workspace.SetmealOverViewVO;
import com.sky.mapper.DishMapper;
import com.sky.mapper.OrdersMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.WorkSpaceService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Service
public class WorkSpaceServiceImpl implements WorkSpaceService {

    @Resource
    private UserMapper userMapper;
    @Resource
    private OrdersMapper ordersMapper;
    @Resource
    private SetmealMapper setmealMapper;
    @Resource
    private DishMapper dishMapper;

    /**
     * 统计一段时间内的BusinessVO数据（核心方法）
     * @param start
     * @param end
     * @return
     */
    @Override
    public BusinessVO businessData(LocalDateTime start, LocalDateTime end){
        //新增用户数
        Long newUsers = userMapper.selectCount(Wrappers.lambdaQuery(User.class)
                .between(User::getCreateTime, start, end));
        //订单完成率
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId, Orders::getStatus, Orders::getAmount, Orders::getUserId, Orders::getPayStatus)
                .between(Orders::getOrderTime, start, end));//时间范围内的全部订单
        List<Orders> completedOrdersList = ordersList.stream()
                .filter(orders -> Orders.Status.COMPLETED.equals(orders.getStatus()))
                .toList();
        if (ObjectUtils.isEmpty(ordersList)) {
            BusinessVO vo = new BusinessVO();
            //新增用户数
            vo.setNewUsers(newUsers);
            //订单完成率
            vo.setOrderCompletionRate(new BigDecimal(0));//订单完成率为0
            //营业额
            vo.setTurnover(new BigDecimal(0));
            //平均客单价
            vo.setUnitPrice(new BigDecimal(0));
            //有效订单数
            vo.setValidOrderCount(0L);
            return vo;
        }
        double i = (Double.parseDouble(ordersList.size() + "") == 0.0) ? 0.0 : (completedOrdersList.size() / Double.parseDouble(ordersList.size() + ""));
        BigDecimal orderCompletionRate = new BigDecimal(i);
        orderCompletionRate = orderCompletionRate.setScale(2, RoundingMode.DOWN);
        //营业额
        BigDecimal turnover = new BigDecimal(0);
        for (Orders completedOrder : completedOrdersList) {
            turnover = turnover.add(completedOrder.getAmount());
        }
        turnover = turnover.setScale(2, RoundingMode.DOWN);
        //平均客单价
        //1. 计算顾客总数 比如今天就一个顾客下2单，一单10块钱，营业额20块钱，平均客单价就是20/1=20
        List<Long> customList = completedOrdersList.stream()
                .map(completedOrder -> completedOrder.getUserId())
                .distinct()
                .toList();
        //2. 计算平均客单价
        BigDecimal unitPrice = customList.size() == 0 ? new BigDecimal(0) : BigDecimal.valueOf(turnover.doubleValue() / customList.size());
        unitPrice = unitPrice.setScale(2, RoundingMode.DOWN);
        //有效订单数
        int validOrderCount = ordersList.stream()
                .filter(order ->
                        //有效订单 = 已完成 && 已支付
                        Orders.Status.COMPLETED.equals(order.getStatus()) &&
                        Orders.PayStatus.PAID.equals(order.getPayStatus()))
                .toList()
                .size();
        //构造vo
        BusinessVO vo = new BusinessVO();
        vo.setNewUsers(newUsers);
        vo.setOrderCompletionRate(orderCompletionRate);
        vo.setTurnover(turnover);
        vo.setUnitPrice(unitPrice);
        vo.setValidOrderCount((long) validOrderCount);
        return vo;
    }

    /**
     * 查询（今日，当start和end设置为某一天时）运营数据
     *
     * @return
     */
    @Override
    public BusinessVO businessData(LocalDate someDay) {
        LocalDateTime todayBegin = LocalDateTime.of(someDay, LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(someDay, LocalTime.MAX);
        return this.businessData(todayBegin, todayEnd);
    }

    /**
     * 获取一段日期内的businessVO
     * @param startDate
     * @param endDate
     * @return
     */
    @Override
    public BusinessVO businessData(LocalDate startDate, LocalDate endDate){
        LocalDateTime todayBegin = LocalDateTime.of(startDate, LocalTime.MIN);
        LocalDateTime todayEnd = LocalDateTime.of(endDate, LocalTime.MAX);
        return this.businessData(todayBegin, todayEnd);
    }

    /**
     * 查询套餐总览
     *
     * @return
     */
    @Override
    public SetmealOverViewVO overviewSetmeals() {
        //查询setmeal
        List<Setmeal> setmeals = setmealMapper.selectList(Wrappers.lambdaQuery(Setmeal.class)
                .select(Setmeal::getId, Setmeal::getStatus));
        //已停售套餐数量
        int discontinued = setmeals.stream()
                .filter(setmeal -> setmeal.getStatus().equals(StatusConstant.DISABLE))
                .toList()
                .size();
        //已启售套餐数量
        int sold = setmeals.stream()
                .filter(setmeal -> setmeal.getStatus().equals(StatusConstant.ENABLE))
                .toList()
                .size();
        //构造vo
        SetmealOverViewVO vo = new SetmealOverViewVO();
        vo.setDiscontinued((long) discontinued);
        vo.setSold((long) sold);
        return vo;
    }

    /**
     * 查询菜品总览
     *
     * @return
     */
    @Override
    public DishOverViewVO overviewDishes() {
        //查询dish
        List<Dish> dishList = dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .select(Dish::getId, Dish::getStatus));
        //已停售菜品数量
        int discontinued = dishList.stream()
                .filter(dish -> dish.getStatus().equals(StatusConstant.DISABLE))
                .toList()
                .size();
        //已启售菜品数量
        int sold = dishList.stream()
                .filter(dish -> dish.getStatus().equals(StatusConstant.ENABLE))
                .toList()
                .size();
        //vo
        DishOverViewVO vo = new DishOverViewVO();
        vo.setDiscontinued((long) discontinued);
        vo.setSold((long) sold);
        return vo;
    }

    /**
     * 查询订单管理数据
     *
     * @return
     */
    @Override
    public OrderOverViewVO overviewOrders() {
        //查询orders
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now.withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = now.withHour(23).withMinute(59).withSecond(59);
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId, Orders::getStatus)
                .between(Orders::getOrderTime, start, end));
        //已取消数量
        int cancelledOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.CANCELLED))
                .toList()
                .size();
        //已完成数量
        int completedOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.COMPLETED))
                .toList()
                .size();
        //待派送数量
        int deliveredOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.CONFIRMED))
                .toList()
                .size();
        //待接单数量
        int waitingOrders = ordersList.stream()
                .filter(orders -> orders.getStatus().equals(Orders.Status.TO_BE_CONFIRMED))
                .toList()
                .size();
        //vo
        OrderOverViewVO vo = new OrderOverViewVO();
        vo.setAllOrders((long) ordersList.size());
        vo.setCancelledOrders((long) cancelledOrders);
        vo.setCompletedOrders((long) completedOrders);
        vo.setDeliveredOrders((long) deliveredOrders);
        vo.setWaitingOrders((long) waitingOrders);
        return vo;
    }
}
