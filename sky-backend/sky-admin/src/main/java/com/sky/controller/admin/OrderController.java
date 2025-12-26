package com.sky.controller.admin;

import com.sky.domain.dto.OrderCancelDTO;
import com.sky.domain.dto.OrderConfirmDTO;
import com.sky.domain.dto.OrderRejectionDTO;
import com.sky.domain.dto.OrderSearchDTO;
import com.sky.domain.vo.OrderStatisticsVO;
import com.sky.domain.vo.OrderVO;
import com.sky.result.Result;
import com.sky.service.OrdersService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/order")
@Tag(name = "订单管理",description = "订单管理接口")
@Slf4j
public class OrderController {

    @Resource
    private OrdersService ordersService;

    /**
     * 接单
     * @param dto
     * @return
     */
    @PutMapping("/confirm")
    @Operation(summary = "接单")
    public Result<?> confirm(@RequestBody OrderConfirmDTO dto){
        log.info("接单: OrderConfirmDTO={}", dto);
        ordersService.confirm(dto);
        return Result.success();
    }

    /**
     * 拒单
     * @param dto
     * @return
     */
    @PutMapping("/rejection")
    @Operation(summary = "拒单")
    public Result<?> rejection(@RequestBody OrderRejectionDTO dto){
        log.info("拒单: OrderRejectionDTO={}", dto);
        ordersService.rejection(dto);
        return Result.success();
    }

    /**
     * 完成订单
     * @param id
     * @return
     */
    @PutMapping("/complete/{id}")
    @Operation(summary = "完成订单")
    public Result<?> complete(@PathVariable Long id){
        log.info("完成订单: id={}", id);
        ordersService.complete(id);
        return Result.success();
    }

    /**
     * 取消订单
     * @param dto
     * @return
     */
    @PutMapping("/cancel")
    @Operation(summary = "取消订单")
    public Result<?> cancel(@RequestBody OrderCancelDTO dto){
        log.info("取消订单: OrderCancelDTO={}", dto);
        ordersService.cancel(dto);
        return Result.success();
    }

    /**
     * 派送订单
     * @return
     */
    @PutMapping("/delivery/{id}")
    @Operation(summary = "派送订单")
    public Result<?> delivery(@PathVariable Long id){
        log.info("取消订单: id={}", id);
        ordersService.delivery(id);
        return Result.success();
    }

    /**
     * 各个状态的订单数量统计
     * @return
     */
    @GetMapping("/statistics")
    @Operation(summary = "各个状态的订单数量统计")
    public Result<OrderStatisticsVO> statistics(){

        Map<String, Long> map = ordersService.statistics();

        OrderStatisticsVO vo = new OrderStatisticsVO();
        vo.setConfirmed(map.get("confirmed"));
        vo.setDeliveryInProgress(map.get("deliveryInProgress"));
        vo.setToBeConfirmed(map.get("toBeConfirmed"));

        log.info("各个状态的订单数量统计: OrderStatisticsVO={}", vo);

        return Result.success(null,vo);
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    @GetMapping("/details/{id}")
    @Operation(summary = "查询订单详情")
    public Result<OrderVO> details(@PathVariable Long id){
        log.info("查询订单详情计: id={}", id);

        OrderVO vo = ordersService.details(id);

        return Result.success(null, vo);
    }

    /**
     * 订单搜索
     * @param dto
     * @return
     */
    @GetMapping("/conditionSearch")
    @Operation(summary = "订单搜索")
    public Result<List<OrderVO>> conditionSearch(@RequestBody OrderSearchDTO dto){
        log.info("订单搜索: OrderSearchDTO={}", dto);
        List<OrderVO> vos = ordersService.conditionSearch(dto);
        return Result.success(null, vos);
    }
}
