package com.sky.domain.vo.workspace;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "查询菜品总览vo")
@Data
public class DishOverViewVO {
    private Long discontinued;
    private Long sold;
}
