package com.sky.domain.vo;

import com.sky.domain.entity.SetmealDish;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "根据id查询套餐vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SetmealVO {
    /**
     * 套餐id
     */
    @Schema(description = "套餐id")
    private Long id;
    /**
     * 套餐图片
     */
    @Schema(description = "套餐图片")
    private String image;
    /**
     * 套餐名称
     */
    @Schema(description = "套餐名称")
    private String name;
    /**
     * 套餐价格
     */
    @Schema(description = "套餐价格")
    private BigDecimal price;
    /**
     * 套餐包含的菜品
     */
    @Schema(description = "套餐包含的菜品")
    private List<SetmealDish> setmealDishes;
    /**
     * 套餐状态：1位起售 0为停售
     */
    @Schema(description = "套餐状态：1位起售 0为停售")
    private Integer status;
    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;
    /**
     * 分类id
     */
    @Schema(description = "分类id")
    private Long categoryId;
    /**
     * 分类名称
     */
    @Schema(description = "分类名称")
    private String categoryName;
    /**
     * 套餐描述
     */
    @Schema(description = "套餐描述")
    private String description;

}
