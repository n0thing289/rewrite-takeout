package com.sky.domain.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 订单统计接口vo
 */
@Schema(description = "订单统计接口vo")
@Data
public class OrdersStatisticsVO {
    @Schema(description = "日期列表，以逗号分隔")
    private String dateList;
    @Schema(description = "订单完成率")
    private BigDecimal orderCompletionRate;
    @Schema(description = "订单数列表，以逗号分隔")
    private String orderCountList;
    @Schema(description = "订单总数")
    private Long totalOrderCount;
    @Schema(description = "有效订单数")
    private Long validOrderCount;
    @Schema(description = "有效订单数列表，以逗号分隔")
    private String  validOrderCountList;

}
