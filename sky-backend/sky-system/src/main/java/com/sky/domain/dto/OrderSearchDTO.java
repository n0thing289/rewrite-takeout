package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@Schema(description = "订单搜索dto")
public record OrderSearchDTO(
        @Schema(description = "")
        LocalDateTime beginTime,

        @Schema(description = "")
        LocalDateTime endTime,

        @Schema(description = "")
        Long number,

        @Schema(description = "页码")
        @Positive(message = ValidMsg.PAGE_POSITIVE)
        Long page,

        @Schema(description = "每页记录数")
        @Positive(message = ValidMsg.PAGE_SIZE_POSITIVE)
        Long pageSize,

        @Schema(description = "")
        String phone,

        @Schema(description = "")
        Integer status
) {
}
