package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "接单dto")
public record OrderConfirmDTO(
        @Schema(description = "订单id")
        Long id,
        @Schema(description = "订单状态 1待付款 2待接单 3已接单 4派送中 5已完成 6已取消 7退款")
        Integer status
) { }
