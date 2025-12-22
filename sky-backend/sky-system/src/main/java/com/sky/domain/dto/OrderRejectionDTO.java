package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "拒单dto")
public record OrderRejectionDTO(
        @Schema(description = "订单id")
        Long id,
        @Schema(description = "拒单原因")
        String rejectionReason
) { }
