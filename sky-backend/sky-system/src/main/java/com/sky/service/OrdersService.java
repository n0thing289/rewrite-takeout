package com.sky.service;

import com.sky.domain.dto.OrderCancelDTO;
import com.sky.domain.dto.OrderConfirmDTO;
import com.sky.domain.dto.OrderRejectionDTO;
import com.sky.domain.dto.OrderSearchDTO;
import com.sky.domain.entity.Orders;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.domain.vo.OrderVO;

import java.util.List;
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
    List<OrderVO> conditionSearch(OrderSearchDTO dto);
}
