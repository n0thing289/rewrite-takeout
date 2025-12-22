package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "各个状态的订单数量统计vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderStatisticsVO {
    @Schema(description = "待派送(已接单)数量")
    Long confirmed;
    @Schema(description = "派送中数量")
    Long deliveryInProgress;
    @Schema(description = "待接单数量")
    Long toBeConfirmed;
}
