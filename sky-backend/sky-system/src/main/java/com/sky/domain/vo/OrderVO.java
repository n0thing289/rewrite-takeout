package com.sky.domain.vo;

import com.sky.domain.entity.OrderDetail;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 查询订单详情vo
 */
@Schema(description = "查询订单详情vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderVO {
    /**
     * 地址
     */
    @Schema(description = "地址")
    private String address;
    /**
     * 地址簿id
     */
    @Schema(description = "地址簿id")
    private Long addressBookId;
    /**
     * 金额
     */
    @Schema(description = "金额")
    private BigDecimal amount;
    /**
     * 取消原因
     */
    @Schema(description = "取消原因")
    private String cancelReason;
    /**
     * 取消时间
     */
    @Schema(description = "取消时间")
    private LocalDateTime cancelTime;
    /**
     * 超时时间
     */
    @Schema(description = "超时时间")
    private LocalDateTime checkoutTime;
    /**
     * 收货人
     */
    @Schema(description = "收货人")
    private String consignee;
    /**
     * 配送状态
     */
    @Schema(description = "配送状态")
    private Integer deliveryStatus;
    /**
     * 送达时间
     */
    @Schema(description = "送达时间")
    private LocalDateTime deliveryTime;
    /**
     * 预计配送时间
     */
    @Schema(description = "预计配送时间")
    private LocalDateTime estimatedDeliveryTime;
    /**
     * id主键
     */
    @Schema(description = "id")
    private Long id;
    /**
     * 订单号
     */
    @Schema(description = "订单号")
    private String number;
    /**
     * 下单时间
     */
    @Schema(description = "下单时间")
    private LocalDateTime orderTime;
    /**
     * 打包费
     */
    @Schema(description = "打包费")
    private Integer packAmount;
    /**
     * 支付方式
     */
    @Schema(description = "支付方式")
    private Integer payMethod;
    /**
     * 支付状态
     */
    @Schema(description = "支付状态")
    private Integer payStatus;
    /**
     * 手机号
     */
    @Schema(description = "手机号")
    private String phone;
    /**
     * 拒单原因
     */
    @Schema(description = "拒单原因")
    private String rejectionReason;
    /**
     * 备注
     */
    @Schema(description = "备注")
    private String remark;
    /**
     * 订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 7退款
     */
    @Schema(description = "订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 7退款")
    private Integer status;
    /**
     * 餐具数量
     */
    @Schema(description = "餐具数量")
    private Integer tablewareNumber;
    /**
     * 餐具数量状态  1按餐量提供  0选择具体数量
     */
    @Schema(description = "餐具数量状态  1按餐量提供  0选择具体数量")
    private Integer tablewareStatus;
    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String userName;
    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long userId;//2026/3/1从userid修改为了userId
    /**
     * 订单菜品信息
     */
    @Schema(description = "订单菜品信息")
    private String orderDishes;
    /**
     * 订单明细
     */
    @Schema(description = "订单明细")
    private List<OrderDetail> orderDetailList;
}
