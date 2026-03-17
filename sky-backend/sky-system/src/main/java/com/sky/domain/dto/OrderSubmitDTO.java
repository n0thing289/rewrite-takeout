package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 *
 * @param addressBookId
 * @param amount
 * @param deliveryStatus
 * @param estimatedDeliveryTime
 * @param packAmount
 * @param payMethod
 * @param remark
 * @param tablewareNumber
 * @param tablewareStatus
 */
@Schema(description = "用户下单dto")
public record OrderSubmitDTO(
        @Schema(description = "地址簿id")
        Long addressBookId,
        @Schema(description = "总金额")
        BigDecimal amount,
        @Schema(description = "配送状态： 1立即送出 0选择具体时间")
        Integer deliveryStatus,
        @Schema(description = "预计送达时间")
        LocalDateTime estimatedDeliveryTime,
        @Schema(description = "打包费")
        Integer packAmount,
        @Schema(description = "付款方式")
        Integer payMethod,
        @Schema(description = "备注")
        String remark,
        @Schema(description = "餐具数量")
        Integer tablewareNumber,
        @Schema(description = "餐具数量状态 1按餐量提供 0选择具体数量")
        Integer tablewareStatus
) {
}
