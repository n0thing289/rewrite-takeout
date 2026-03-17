package com.sky.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.sky.domain.dto.*;
import com.sky.domain.entity.Orders;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.OrderPaymentVO;
import com.sky.domain.vo.OrderSubmitVO;
import com.sky.domain.vo.OrderVO;

import java.util.Map;

/**
 * @author 28927
 * @description 针对表【orders(订单表)】的数据库操作Service
 * @createDate 2025-12-09 10:29:19
 */
public interface OrdersService extends IService<Orders> {
    /**
     * 接单
     * @param dto
     */
    void confirm(OrderConfirmDTO dto);

    /**
     * 拒单
     * @param dto
     */
    void rejection(OrderRejectionDTO dto);

    /**
     * 完成订单
     * @param id
     */
    void complete(Long id);

    /**
     * 取消订单
     * @param dto
     */
    void cancel(OrderCancelDTO dto);

    /**
     * 派送订单
     * @param id
     */
    void delivery(Long id);

    /**
     * 各个状态的订单数量统计
     * @return
     */
    Map<String, Long> statistics();

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    OrderVO details(Long id);

    /**
     * 订单搜索
     * @param dto
     * @return
     */
    BasePageQueryVO<OrderVO> conditionSearch(OrderSearchDTO dto);

    /**
     * 历史订单查询
     * @param dto
     * @return
     */
    PageInfo<OrderVO> historyOrders(HistoryOrdersPageQueryDTO dto);

    /**
     * 用户下单
     * @param dto
     * @return
     */
    OrderSubmitVO submit(OrderSubmitDTO dto);

    /**
     * 订单支付
     * @param orderNumber
     * @param paymethod
     * @return
     */
    OrderPaymentVO payment(OrderPaymentDTO dto);

    /**
     * 客户催单
     * @param id
     */
    void reminder(Long id);
}
