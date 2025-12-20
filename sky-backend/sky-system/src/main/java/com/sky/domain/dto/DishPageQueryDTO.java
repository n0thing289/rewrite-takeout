package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

/**
 * 菜品分页查询dto
 * @param categoryId
 * @param name
 * @param page
 * @param pageSize
 * @param status
 */
@Schema(description = "菜品分页查询dto")
public record DishPageQueryDTO(
        @Schema(description = "分类id")
        Long categoryId,

        @Schema(description = "菜品名称")
        String name,

        @Schema(description = "页码")
        @Positive(message = ValidMsg.PAGE_POSITIVE)
        Integer page,

        @Schema(description = "每页记录数")
        @Positive(message = ValidMsg.PAGE_SIZE_POSITIVE)
        Integer pageSize,

        @Schema(description = "分类状态")
        Integer status
) {
}
