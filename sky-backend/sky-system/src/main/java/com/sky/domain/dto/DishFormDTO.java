package com.sky.domain.dto;

import com.sky.domain.entity.DishFlavor;
import com.sky.validation.ValidMsg;
import com.sky.validation.groups.UpdateDishGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

import java.math.BigDecimal;
import java.util.List;

/**
 * 新增菜品dto
 * @param id
 * @param image
 * @param name
 * @param price
 * @param status
 * @param categoryId
 * @param description
 * @param flavors
 */
@Schema(description = "新增菜品dto")
public record DishFormDTO(

        @Schema(description = "菜品id")
        @NotNull(groups = UpdateDishGroup.class)
        Long id,

        @Schema(description = "菜品图片路径")
        @NotBlank(message = ValidMsg.NOT_BlANK)
        String image,

        @Schema(description = "菜品名称")
        @NotBlank(message = ValidMsg.NOT_BlANK)
        String name,

        @Schema(description = "菜品价格")
        @NotNull(message = ValidMsg.NOT_NULL)
        @Min(value = 0, message = ValidMsg.NOT_NEGATIVE)
        BigDecimal price,

        @Schema(description = "菜品状态：1为起售，0为停售")
        @Range(min = 0, max = 1, message = ValidMsg.ONLY_ZERO_OR_ONE)
        Integer status,

        @Schema(description = "分类id")
        @NotNull(message = ValidMsg.NOT_NULL)
        Long categoryId,

        @Schema(description = "菜品描述")
        String description,

        @Schema(description = "口味")
        List<DishFlavor> flavors
) { }
