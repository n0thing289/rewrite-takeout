package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 用户下单vo
 */
@Schema(description = "用户下单vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderSubmitVO {
    /**
     * 订单id
     */
    @Schema(description = "订单id")
    private Long id;
    /**
     * 订单金额
     */
    @Schema(description = "订单金额")
    private BigDecimal orderAmount;
    /**
     * 订单号
     */
    @Schema(description = "订单号")
    private String  orderNumber;
    /**
     * 下单时间
     */
    @Schema(description = "下单时间")
    private LocalDateTime orderTime;
}
