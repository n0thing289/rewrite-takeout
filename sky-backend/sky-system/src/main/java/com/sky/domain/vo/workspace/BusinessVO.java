package com.sky.domain.vo.workspace;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;

@Schema(description = "查询今日运营数据vo")
@Data
public class BusinessVO {
    @Schema(description = "新增用户数")
    private Long newUsers;
    @Schema(description = "订单完成率")
    private BigDecimal orderCompletionRate;
    @Schema(description = "营业额")
    private BigDecimal turnover;
    @Schema(description = "平均客单价")
    private BigDecimal unitPrice;
    @Schema(description = "有效订单数")
    private Long validOrderCount;
}
