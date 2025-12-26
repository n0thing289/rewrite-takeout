package com.sky.domain.vo;

import com.sky.domain.entity.SetmealDish;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "根据id查询套餐vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SetmealVO {
    @Schema(description = "套餐id")
    private Long id;
    @Schema(description = "套餐图片")
    private String image;
    @Schema(description = "套餐名称")
    private String name;
    @Schema(description = "套餐价格")
    private BigDecimal price;
    @Schema(description = "套餐包含的菜品")
    private List<SetmealDish> setmealDishes;
    @Schema(description = "套餐状态：1位起售 0为停售")
    private Integer status;
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
    @Schema(description = "分类id")
    private Long categoryId;
    @Schema(description = "分类名称")
    private String categoryName;
    @Schema(description = "套餐描述")
    private String description;

}
