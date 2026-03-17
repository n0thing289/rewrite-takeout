package com.sky.task;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.constant.MessageConstant;
import com.sky.domain.entity.Orders;
import com.sky.mapper.OrdersMapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j
public class OrderTask {

    @Resource
    private OrdersMapper ordersMapper;

    /**
     * 处理超时订单
     */
    @Scheduled(cron = "0 * * * * ?")//每分钟触发一次
    public void processTimeoutOrder() {
        log.info("定时处理超时订单: {}", LocalDateTime.now());
        //根据状态和下单时间来处理
        //超时15分钟 = 现在时间 - 下单时间
        LocalDateTime orderTime = LocalDateTime.now().minusMinutes(15L);
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId)
                .eq(Orders::getStatus, Orders.Status.PENDING_PAYMENT)
                .le(Orders::getOrderTime, orderTime));
        ordersList.forEach(orders -> {
            orders.setStatus(Orders.Status.CANCELLED);
            orders.setCancelReason(MessageConstant.ORDER_OVERTIME_AUTO_CANCEL);
            orders.setCancelTime(LocalDateTime.now());
        });
        ordersMapper.updateById(ordersList);
    }

    /**
     * 处理一直处于派送中的订单
     */
    @Scheduled(cron = "0 0 1 * * ?")//每天凌晨1点触发一次
    public void processDeliveryOrder() {
        log.info("定时处理一直处于派送中的订单: {}", LocalDateTime.now());
        LocalDateTime orderTime = LocalDateTime.now().minusMinutes(60L);
        List<Orders> ordersList = ordersMapper.selectList(Wrappers.lambdaQuery(Orders.class)
                .select(Orders::getId)
                .eq(Orders::getStatus, Orders.Status.DELIVERY_IN_PROGRESS)
                .le(Orders::getOrderTime, orderTime));
        ordersList.forEach(orders -> {
            orders.setStatus(Orders.Status.COMPLETED);
        });
        ordersMapper.updateById(ordersList);
    }
}
