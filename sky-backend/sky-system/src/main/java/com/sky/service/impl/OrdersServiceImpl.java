package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sky.domain.dto.OrderCancelDTO;
import com.sky.domain.dto.OrderConfirmDTO;
import com.sky.domain.dto.OrderRejectionDTO;
import com.sky.domain.dto.OrderSearchDTO;
import com.sky.domain.entity.OrderDetail;
import com.sky.domain.entity.Orders;
import com.sky.domain.vo.OrderVO;
import com.sky.mapper.OrderDetailMapper;
import com.sky.mapper.OrdersMapper;
import com.sky.service.OrdersService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 28927
 * @description 针对表【orders(订单表)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
        implements OrdersService {

    @Resource
    private OrdersMapper ordersMapper;

    @Resource
    private OrderDetailMapper orderDetailMapper;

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
    public List<OrderVO> conditionSearch(OrderSearchDTO dto) {
        //判断
        boolean haveBeginTime = !ObjectUtils.isEmpty(dto.beginTime());
        boolean haveEndTime = !ObjectUtils.isEmpty(dto.endTime());
        boolean haveNumber = !ObjectUtils.isEmpty(dto.number());
        boolean havePhone = !ObjectUtils.isEmpty(dto.phone());
        boolean haveStatus = !ObjectUtils.isEmpty(dto.status());
        //orders
        List<Orders> orders = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .eq(haveNumber, Orders::getNumber, dto.number())
                .eq(havePhone, Orders::getPhone, dto.phone())
                .eq(haveStatus, Orders::getStatus, dto.status())
                .between(haveBeginTime && haveEndTime, Orders::getOrderTime, dto.beginTime(), dto.endTime()));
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
        return vos;
    }

    /**
     * 给定订单id, 然后在orderDetail列表中查找对应的订单明细,生成字符串形式的订单包含的菜品
     * @return 订单包含的菜品，以字符串形式展示
     */
    public static String getOrderDishes(Long id, List<OrderDetail> orderDetails) {
        //转换
        List<String> names = orderDetails.stream()
                .filter(orderDetail->orderDetail.getOrderId().equals(id))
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
}




