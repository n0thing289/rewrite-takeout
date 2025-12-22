package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "取消订单dto")
public record OrderCancelDTO(
        @Schema(description = "订单id")
        Long id,
        @Schema(description = "订单取消原因")
        String cancelReason
) { }
