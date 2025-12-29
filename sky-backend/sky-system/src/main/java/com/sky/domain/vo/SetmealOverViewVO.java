package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "查询套餐总览vo")
@Data
public class SetmealOverViewVO {
    @Schema(description = "")
    private Long discontinued;
    @Schema(description = "")
    private Long sold;
}
