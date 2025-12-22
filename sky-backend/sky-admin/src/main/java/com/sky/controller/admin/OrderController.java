package com.sky.controller.admin;

import com.sky.domain.dto.OrderCancelDTO;
import com.sky.domain.dto.OrderConfirmDTO;
import com.sky.domain.dto.OrderRejectionDTO;
import com.sky.domain.dto.OrderSearchDTO;
import com.sky.domain.vo.OrderStatisticsVO;
import com.sky.domain.vo.OrderVO;
import com.sky.result.ApiResult;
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
    public ApiResult<?> confirm(@RequestBody OrderConfirmDTO dto){
        log.info("接单: OrderConfirmDTO={}", dto);
        ordersService.confirm(dto);
        return ApiResult.success();
    }

    /**
     * 拒单
     * @param dto
     * @return
     */
    @PutMapping("/rejection")
    @Operation(summary = "拒单")
    public ApiResult<?> rejection(@RequestBody OrderRejectionDTO dto){
        log.info("拒单: OrderRejectionDTO={}", dto);
        ordersService.rejection(dto);
        return ApiResult.success();
    }

    /**
     * 完成订单
     * @param id
     * @return
     */
    @PutMapping("/complete/{id}")
    @Operation(summary = "完成订单")
    public ApiResult<?> complete(@PathVariable Long id){
        log.info("完成订单: id={}", id);
        ordersService.complete(id);
        return ApiResult.success();
    }

    /**
     * 取消订单
     * @param dto
     * @return
     */
    @PutMapping("/cancel")
    @Operation(summary = "取消订单")
    public ApiResult<?> cancel(@RequestBody OrderCancelDTO dto){
        log.info("取消订单: OrderCancelDTO={}", dto);
        ordersService.cancel(dto);
        return ApiResult.success();
    }

    /**
     * 派送订单
     * @return
     */
    @PutMapping("/delivery/{id}")
    @Operation(summary = "派送订单")
    public ApiResult<?> delivery(@PathVariable Long id){
        log.info("取消订单: id={}", id);
        ordersService.delivery(id);
        return ApiResult.success();
    }

    /**
     * 各个状态的订单数量统计
     * @return
     */
    @GetMapping("/statistics")
    @Operation(summary = "各个状态的订单数量统计")
    public ApiResult<OrderStatisticsVO> statistics(){

        Map<String, Long> map = ordersService.statistics();

        OrderStatisticsVO vo = new OrderStatisticsVO();
        vo.setConfirmed(map.get("confirmed"));
        vo.setDeliveryInProgress(map.get("deliveryInProgress"));
        vo.setToBeConfirmed(map.get("toBeConfirmed"));

        log.info("各个状态的订单数量统计: OrderStatisticsVO={}", vo);

        return ApiResult.success(null,vo);
    }

    /**
     * 查询订单详情
     * @param id
     * @return
     */
    @GetMapping("/details/{id}")
    @Operation(summary = "查询订单详情")
    public ApiResult<OrderVO> details(@PathVariable Long id){
        log.info("查询订单详情计: id={}", id);

        OrderVO vo = ordersService.details(id);

        return ApiResult.success(null, vo);
    }

    /**
     * 订单搜索
     * @param dto
     * @return
     */
    @GetMapping("/conditionSearch")
    @Operation(summary = "订单搜索")
    public ApiResult<List<OrderVO>> conditionSearch(@RequestBody OrderSearchDTO dto){
        log.info("订单搜索: OrderSearchDTO={}", dto);
        List<OrderVO> vos = ordersService.conditionSearch(dto);
        return ApiResult.success(null, vos);
    }
}
