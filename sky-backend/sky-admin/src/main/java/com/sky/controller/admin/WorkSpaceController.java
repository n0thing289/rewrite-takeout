package com.sky.controller.admin;

import com.sky.domain.vo.workspace.BusinessVO;
import com.sky.domain.vo.workspace.DishOverViewVO;
import com.sky.domain.vo.workspace.OrderOverViewVO;
import com.sky.domain.vo.workspace.SetmealOverViewVO;
import com.sky.result.Result;
import com.sky.service.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Tag(name = "工作台相关接口")
@RestController
@RequestMapping("/admin/workspace")
@Tag(name = "工作台", description = "工作台接口")
@Slf4j
public class WorkSpaceController {

    @Resource
    private WorkSpaceService workSpaceServiceImpl;

    /**
     * 查询今日运营数据
     *
     * @return
     */
    @GetMapping("/businessData")
    @Operation(summary = "查询今日运营数据")
    public Result<BusinessVO> businessData() {
        log.info("查询今日运营数据");
        LocalDate nowDay = LocalDateTime.now().toLocalDate();
        BusinessVO vo = workSpaceServiceImpl.businessData(nowDay);
        return Result.success(vo);
    }

    /**
     * 查询套餐总览
     *
     * @return
     */
    @GetMapping("/overviewSetmeals")
    @Operation(summary = "查询套餐总览")
    public Result<SetmealOverViewVO> overviewSetmeals() {
        log.info("查询套餐总览");
        SetmealOverViewVO vo = workSpaceServiceImpl.overviewSetmeals();
        return Result.success(vo);
    }

    /**
     * 查询菜品总览
     *
     * @return
     */
    @GetMapping("/overviewDishes")
    @Operation(summary = "查询菜品总览")
    public Result<DishOverViewVO> overviewDishes() {
        log.info("查询菜品总览");
        DishOverViewVO vo = workSpaceServiceImpl.overviewDishes();
        return Result.success(vo);
    }

    /**
     * 查询订单管理数据
     * @return
     */
    @GetMapping("/overviewOrders")
    @Operation(summary = "查询订单管理数据")
    public Result<OrderOverViewVO> overviewOrders() {
        log.info("查询订单管理数据");
        OrderOverViewVO vo = workSpaceServiceImpl.overviewOrders();
        return Result.success(vo);
    }
}
