package com.sky.mapper;

import com.sky.domain.entity.Orders;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.sky.domain.vo.OrderVO;

import java.util.List;

/**
* @author 28927
* @description 针对表【orders(订单表)】的数据库操作Mapper
* @createDate 2025-12-09 10:29:19
* @Entity com.sky.domain.entity.Orders
*/
public interface OrdersMapper extends BaseMapper<Orders> {

    List<OrderVO> historyOrders(Integer status);
}




