package com.sky.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sky.domain.entity.Orders;
import com.sky.service.OrdersService;
import com.sky.mapper.OrdersMapper;
import org.springframework.stereotype.Service;

/**
* @author 28927
* @description 针对表【orders(订单表)】的数据库操作Service实现
* @createDate 2025-12-09 10:29:19
*/
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
    implements OrdersService{

}




