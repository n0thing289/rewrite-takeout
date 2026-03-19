package com.sky.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.domain.dto.*;
import com.sky.domain.entity.*;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.OrderPaymentVO;
import com.sky.domain.vo.OrderSubmitVO;
import com.sky.domain.vo.OrderVO;
import com.sky.exception.BaseException;
import com.sky.mapper.AddressBookMapper;
import com.sky.mapper.OrderDetailMapper;
import com.sky.mapper.OrdersMapper;
import com.sky.mapper.UserMapper;
import com.sky.service.AddressBookService;
import com.sky.service.OrdersService;
import com.sky.service.ShoppingCartService;
import com.sky.service.UserService;
import com.sky.websocket.WebSocketServer;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author 28927
 * @description 针对表【orders(订单表)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
        implements OrdersService {

    @Resource
    private ShoppingCartService shoppingCartService;

    @Resource
    private AddressBookService addressBookService;

    @Resource
    private UserService userService;

    @Resource
    private OrdersMapper ordersMapper;

    @Resource
    private OrderDetailMapper orderDetailMapper;

    @Resource
    private AddressBookMapper addressBookMapper;

    @Resource
    private UserMapper userMapper;

    @Resource
    private WebSocketServer webSocketServer;
    /**
     * 接单
     *
     * @param dto
     */
    @Override
    public void confirm(OrderConfirmDTO dto) {

        Orders orders = new Orders();
        orders.setId(dto.id());
        orders.setStatus(Orders.Status.CONFIRMED);
        // update status
        ordersMapper.updateById(orders);
    }

    /**
     * 拒单
     *
     * @param dto
     */
    @Override
    public void rejection(OrderRejectionDTO dto) {

        Orders orders = new Orders();
        orders.setId(dto.id());
        orders.setStatus(Orders.Status.REJECT);
        orders.setRejectionReason(dto.rejectionReason());
        // update rejection_reason
        ordersMapper.updateById(orders);
    }

    /**
     * 完成订单
     *
     * @param id
     */
    @Override
    public void complete(Long id) {

        Orders orders = new Orders();
        orders.setId(id);
        orders.setStatus(Orders.Status.COMPLETED);
        orders.setDeliveryTime(LocalDateTime.now());
        //update status
        ordersMapper.updateById(orders);
    }

    /**
     * 取消订单
     *
     * @param dto
     */
    @Override
    public void cancel(OrderCancelDTO dto) {

        Orders orders = new Orders();
        orders.setId(dto.id());
        orders.setStatus(Orders.Status.CANCELLED);
        orders.setCancelReason(dto.cancelReason());
        orders.setCancelTime(LocalDateTime.now());
        //update status
        ordersMapper.updateById(orders);
    }

    /**
     * 派送订单
     *
     * @param id
     */
    @Override
    public void delivery(Long id) {

        Orders orders = new Orders();
        orders.setId(id);
        orders.setStatus(Orders.Status.DELIVERY_IN_PROGRESS);
        //update status
        ordersMapper.updateById(orders);
    }

    /**
     * 各个状态的订单数量统计
     *
     * @return
     */
    @Override
    public Map<String, Long> statistics() {
        //待派送(已接单)数量
        Long confirmed = ordersMapper.selectCount(Wrappers.lambdaQuery(Orders.class)
                .eq(Orders::getStatus, Orders.Status.CONFIRMED));
        //派送中数量
        Long deliveryInProgress = ordersMapper.selectCount(Wrappers.lambdaQuery(Orders.class)
                .eq(Orders::getStatus, Orders.Status.DELIVERY_IN_PROGRESS));
        //待接单数量
        Long toBeConfirmed = ordersMapper.selectCount(Wrappers.lambdaQuery(Orders.class)
                .eq(Orders::getStatus, Orders.Status.TO_BE_CONFIRMED));
        //生成map
        HashMap<String, Long> map = new HashMap<>();
        map.put("confirmed", confirmed);
        map.put("deliveryInProgress", deliveryInProgress);
        map.put("toBeConfirmed", toBeConfirmed);
        //返回
        return map;
    }

    /**
     * 查询订单详情
     *
     * @param id
     * @return
     */
    @Override
    public OrderVO details(Long id) {
        //orders
        Orders orders = ordersMapper.selectById(id);
        //order_detail
        List<OrderDetail> orderDetails = orderDetailMapper.selectList(Wrappers.lambdaQuery(OrderDetail.class)
                .eq(OrderDetail::getOrderId, orders.getId()));
        //vo
        OrderVO vo = new OrderVO();
        BeanUtils.copyProperties(orders, vo);
        vo.setOrderDetailList(orderDetails);
        vo.setOrderDishes(getOrderDishes(orders.getId(), orderDetails));
        //返回
        return vo;
    }

    /**
     * 订单搜索
     *
     * @param dto
     * @return
     */
    @Override
    public BasePageQueryVO<OrderVO> conditionSearch(OrderSearchDTO dto) {
        //判断
        boolean haveBeginTime = !ObjectUtils.isEmpty(dto.beginTime());
        boolean haveEndTime = !ObjectUtils.isEmpty(dto.endTime());
        boolean haveNumber = !ObjectUtils.isEmpty(dto.number());
        boolean havePhone = !ObjectUtils.isEmpty(dto.phone());
        boolean haveStatus = !ObjectUtils.isEmpty(dto.status());
        //orders
        PageHelper.startPage(dto.page(), dto.pageSize());
        List<Orders> orders = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .eq(haveNumber, Orders::getNumber, dto.number())
                .eq(havePhone, Orders::getPhone, dto.phone())
                .eq(haveStatus, Orders::getStatus, dto.status())
                .between(haveBeginTime && haveEndTime, Orders::getOrderTime, dto.beginTime(), dto.endTime())
                .orderByDesc(Orders::getOrderTime));
        if (ObjectUtils.isEmpty(orders)) {
            return new BasePageQueryVO<>(0L, Collections.emptyList());
        }
        //把orderIds的订单明细查询出来
        List<Long> orderIds = orders.stream().map(Orders::getId).toList();
        List<OrderDetail> orderDetails = orderDetailMapper.selectList(Wrappers.lambdaQuery(OrderDetail.class)
                .select(OrderDetail::getName, OrderDetail::getOrderId)
                .in(OrderDetail::getOrderId, orderIds));
        //生成vo
        List<OrderVO> vos = new ArrayList<>();
        orders.forEach(order -> {
            OrderVO vo = new OrderVO();
            BeanUtils.copyProperties(order, vo, "orderDetailList");
            vo.setOrderDishes(getOrderDishes(order.getId(), orderDetails));//从一堆orderDetail中找出当前订单的订单明细并生成字符串版
            vos.add(vo);
        });
        //返回
        long total = ((Page<Orders>) orders).getTotal();
        return new BasePageQueryVO<>(total, vos);
    }

    /**
     * 历史订单查询
     *
     * @param dto
     * @return
     */
    @Override
    public PageInfo<OrderVO> historyOrders(HistoryOrdersPageQueryDTO dto) {
        PageHelper.startPage(dto.page(), dto.pageSize());
        Integer status = dto.status();
        //查主表
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .eq(!ObjectUtils.isEmpty(status), Orders::getStatus, status)
                .eq(Orders::getUserId, BaseContext.getCurrentId())
                .orderByDesc(Orders::getOrderTime));
        if (CollectionUtils.isEmpty(ordersList)) {
            // 无数据时直接返回空分页结果，避免后续空指针
            return new PageInfo<>(Collections.emptyList());
        }
        Map<Long, Orders> ordersMap = ordersList.stream()
                .collect(Collectors.toMap(Orders::getId, orders -> orders));
        //查副表
        List<Long> orderIds = ordersList.stream().map(Orders::getId).toList();
        List<OrderDetail> orderDetailList = orderDetailMapper.selectList(Wrappers.lambdaQuery(OrderDetail.class)
                .in(OrderDetail::getOrderId, orderIds));
        Map<Long, List<OrderDetail>> orderDetailListByGrouping = orderDetailList.stream()
                .collect(Collectors.groupingBy(OrderDetail::getOrderId));
        //组装数据
        List<OrderVO> orderVOList = new ArrayList<>();
        for (Orders orders : ordersList) {
            OrderVO vo = new OrderVO();
            //设置order相关属性
            BeanUtils.copyProperties(orders, vo);
            //设置对应的orderDetailList
            vo.setOrderDetailList(orderDetailListByGrouping.getOrDefault(orders.getId(), Collections.emptyList()));
            orderVOList.add(vo);
        }
        //封装成PageInfo, 由于PageHelper会拦截第一个sql查询，返回的是一个特殊的List实现，交给PageInfo构造后也能得出总数
        Page<Orders> ordersPage = (Page<Orders>) ordersList;
        System.out.println(ordersPage);
        PageInfo<OrderVO> info = new PageInfo<>(orderVOList);
        info.setTotal(ordersPage.getTotal());
        return info;
    }

    /**
     * 用户下单
     *
     * @param dto
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public OrderSubmitVO submit(OrderSubmitDTO dto) {
        //获取当前用户购物车数据
        List<ShoppingCart> shoppingCartList = shoppingCartService.listByCurrentUserId();
        if (ObjectUtils.isEmpty(shoppingCartList)) {
            throw new BaseException(MessageConstant.SHOPPING_CART_IS_NULL);
        }
        //根据地址蒲id 查询地址
        AddressBook addressBook = addressBookService.getById(dto.addressBookId());
        if (ObjectUtils.isEmpty(addressBook)) {
            throw new BaseException(MessageConstant.ADDRESS_BOOK_IS_NULL);
        }
        //根据用户id查询用户名
        User user = userService.getById(BaseContext.getCurrentId());
        if (ObjectUtils.isEmpty(user)) {
            throw new BaseException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        //1.插入到orders表中
        Orders orders = getOrdersByFilled(addressBook, user, dto);
        ordersMapper.insert(orders);
        //2.插入到order_detail表中
        //  根据购物车数据和orders的id生成订单明细
        List<OrderDetail> orderDetailList = getOrderDetailListByShoppingCartListAndOrderId(shoppingCartList, orders.getId());
        orderDetailMapper.insert(orderDetailList);
        //3.清空当前用户的购物车
        shoppingCartService.cleanByCurrentUserId();
        //vo
        return OrderSubmitVO.builder()
                .id(orders.getId())
                .orderAmount(orders.getAmount())
                .orderNumber(orders.getNumber())
                .orderTime(orders.getOrderTime())
                .build();
    }

    /**
     * 订单支付
     *
     * @return
     */
    @Override
    public OrderPaymentVO payment(OrderPaymentDTO dto) {
        //调用微信支付接口

        //修改订单支付结果
        paySuccess(dto.orderNumber());
        return null;
    }

    /**
     * 客户催单
     *
     * @param id
     */
    @Override
    public void reminder(Long id) {
        Orders orders = ordersMapper.selectById(id);
        if(orders== null){
            throw new BaseException(MessageConstant.ORDER_NOT_FOUND);
        }
        //用户催单
        Map<String, Object> map = Map.of(
                "type", 2,
                "orderId", id,
                "content", "订单号: " + orders.getNumber());
        //向浏览器推送消息
        webSocketServer.sendToAllClient(JSON.toJSONString(map));
    }

    /**
     * 支付成功修改订单状态
     */
    private void paySuccess(String orderNumber){
        Orders orders = ordersMapper.selectOne(Wrappers.lambdaQuery(Orders.class)
                .eq(Orders::getUserId, BaseContext.getCurrentId())
                .eq(Orders::getNumber, orderNumber));
        //修改订单状态
        orders.setStatus(Orders.Status.TO_BE_CONFIRMED);
        orders.setPayStatus(Orders.PayStatus.PAID);
        orders.setCheckoutTime(LocalDateTime.now());
        ordersMapper.updateById(orders);
        //来单提醒
        Map<String, Object> map = new HashMap<>();
        map.put("type",1);//1表示来单提醒， 2表示客户催单
        map.put("orderId",orders.getId());
        map.put("content", "订单号: "+ orders.getNumber());
        webSocketServer.sendToAllClient(JSON.toJSONString(map));
    }

    /**
     * 给定订单id, 然后在orderDetail列表中查找对应的订单明细,生成字符串形式的订单包含的菜品
     *
     * @return 订单包含的菜品，以字符串形式展示
     */
    private static String getOrderDishes(Long id, List<OrderDetail> orderDetails) {
        //转换
        List<String> names = orderDetails.stream()
                .filter(orderDetail -> orderDetail.getOrderId().equals(id))
                .map(OrderDetail::getName)
                .toList();
        //生成
        StringBuilder orderDishes = new StringBuilder();
        for (int i = 0; i < names.size(); i++) {
            orderDishes.append(names.get(i));
            if (i != names.size() - 1) orderDishes.append(",");
        }
        //返回
        return orderDishes.toString();
    }

    /**
     * 根据参数填充到一个新的orders对象并返回
     *
     * @param addressBook
     * @param user
     * @param dto
     * @return
     */
    private Orders getOrdersByFilled(AddressBook addressBook, User user, OrderSubmitDTO dto) {
        Orders orders = new Orders();
        BeanUtils.copyProperties(dto, orders);
        String address = addressBook.getProvinceName() + addressBook.getCityName() + addressBook.getDistrictName() + addressBook.getDetail();
        //补充orders
        orders.setNumber(String.valueOf(System.currentTimeMillis()));//设置订单号
        orders.setStatus(Orders.Status.TO_BE_CONFIRMED);//设置下单时的状态
        orders.setUserId(BaseContext.getCurrentId());//给用户端的token同样有id负载，所以这样拿就行了
        orders.setOrderTime(LocalDateTime.now());//设置下单时间
        orders.setPayStatus(Orders.PayStatus.NOPAY);//设置支付状态
        orders.setPhone(addressBook.getPhone());
        orders.setAddress(address);
        orders.setUserName(user.getName());
        orders.setConsignee(addressBook.getConsignee());
        return orders;
    }

    /**
     * 根据购物车数据和orders的id生成订单明细
     * @param shoppingCartList
     * @return
     */
    private List<OrderDetail> getOrderDetailListByShoppingCartListAndOrderId(List<ShoppingCart> shoppingCartList, Long orderId) {
        ArrayList<OrderDetail> orderDetails = new ArrayList<>();
        shoppingCartList.forEach(shoppingCart -> {
            OrderDetail detail = new OrderDetail();
            BeanUtils.copyProperties(shoppingCart, detail, "id", "userId", "createTime");
            detail.setOrderId(orderId);//关联orders表
            orderDetails.add(detail);
        });
        return orderDetails;
    }
}




