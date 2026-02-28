package com.sky.service;

import com.sky.domain.vo.workspace.BusinessVO;
import com.sky.domain.vo.workspace.DishOverViewVO;
import com.sky.domain.vo.workspace.OrderOverViewVO;
import com.sky.domain.vo.workspace.SetmealOverViewVO;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface WorkSpaceService {

    BusinessVO businessData(LocalDateTime start, LocalDateTime end);

    /**
     * 查询今日运营数据
     * @return
     */
    BusinessVO businessData(LocalDate someDay);

    BusinessVO businessData(LocalDate startDate, LocalDate endDate);

    /**
     * 查询套餐总览
     * @return
     */
    SetmealOverViewVO overviewSetmeals();

    /**
     * 查询菜品总览
     * @return
     */
    DishOverViewVO overviewDishes();

    /**
     * 查询订单管理数据
     * @return
     */
    OrderOverViewVO overviewOrders();
}
