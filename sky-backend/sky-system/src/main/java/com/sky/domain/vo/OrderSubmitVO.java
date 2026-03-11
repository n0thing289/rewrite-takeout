package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Schema(description = "用户下单vo")
@Data
public class OrderSubmitVO {
    @Schema(description = "订单id")
    private Long id;
    @Schema(description = "订单金额")
    private BigDecimal orderAmount;
    @Schema(description = "订单号")
    private String  orderNumber;
    @Schema(description = "下单时间")
    private LocalDateTime orderTime;
}
