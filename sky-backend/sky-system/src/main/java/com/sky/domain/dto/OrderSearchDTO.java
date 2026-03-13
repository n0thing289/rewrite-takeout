package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

/**
 *
 * @param beginTime
 * @param endTime
 * @param number
 * @param page
 * @param pageSize
 * @param phone
 * @param status
 */
@Schema(description = "订单搜索dto")
public record OrderSearchDTO(
        @Schema(description = "起始时间")
        LocalDateTime beginTime,

        @Schema(description = "结束时间")
        LocalDateTime endTime,

        @Schema(description = "订单号")
        Long number,

        @Schema(description = "页码")
        @Positive(message = ValidMsg.PAGE_POSITIVE)
        Integer page,

        @Schema(description = "每页记录数")
        @Positive(message = ValidMsg.PAGE_SIZE_POSITIVE)
        Integer pageSize,

        @Schema(description = "手机号")
        String phone,

        @Schema(description = "订单状态")
        Integer status
) {
}
