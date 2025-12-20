package com.sky.domain.vo;

import com.sky.domain.entity.Dish;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 菜品分页查询vo
 */
@Schema(description = "菜品分页查询vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Deprecated
public class DishPageQueryVO {
    @Schema(description = "总记录数")
    private Long total;
    @Schema(description = "当前页数据")
    private List<Dish> records;
}