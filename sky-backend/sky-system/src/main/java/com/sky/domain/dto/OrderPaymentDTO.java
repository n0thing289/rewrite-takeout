package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "订单支付dto")
public record OrderPaymentDTO(
        /**
         * 订单号
         */
        @Schema(description = "订单号")
        String orderNumber,
        /**
         * 支付方式
         */
        @Schema(description = "支付方式")
        Integer payMethod
) {
}
