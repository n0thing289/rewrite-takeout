package com.sky.domain.dto;

import com.sky.domain.entity.SetmealDish;
import com.sky.validation.ValidMsg;
import com.sky.validation.groups.UpdateSetmealGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * 新增/修改套餐dto
 * @param id
 * @param image
 * @param name
 * @param price
 * @param setmealDishes
 * @param status
 * @param categoryId
 * @param description
 */
@Schema(description = "新增/修改套餐dto")
public record SetmealFormDTO(
        @Schema(description = "套餐id")
        @NotNull(groups = UpdateSetmealGroup.class, message = ValidMsg.NOT_NULL)
        Long id,

        @Schema(description = "套餐图片")
        @NotBlank(message = ValidMsg.NOT_BlANK)
        String image,

        @Schema(description = "套餐名称")
        @NotBlank(message = ValidMsg.NOT_BlANK)
        String name,

        @Schema(description = "套餐价格")
        @NotNull(message = ValidMsg.NOT_NULL)
        BigDecimal price,

        @Schema(description = "套餐包含的菜品")
        @NotNull(message = ValidMsg.NOT_NULL)
        List<SetmealDish> setmealDishes,

        @Schema(description = "套餐状态：1位起售 0为停售")
        @NotNull(message = ValidMsg.NOT_NULL)
        Integer status,

        @Schema(description = "分类id")
        @NotNull(message = ValidMsg.NOT_NULL)
        Long categoryId,

        @Schema(description = "套餐描述")
        String description
) { }