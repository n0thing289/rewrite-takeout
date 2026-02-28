package com.sky.domain.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 营业额统计vo
 */
@Schema(description = "营业额统计vo")
@Data
public class TurnoverStatisticVO {
    @Schema(description = "日期列表")
    private String dateList;
    @Schema(description = "营业额列表")
    private String turnoverList;
}
