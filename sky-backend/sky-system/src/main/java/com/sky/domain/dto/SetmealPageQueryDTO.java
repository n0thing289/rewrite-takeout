package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

/**
 *
 * @param categoryId
 * @param name
 * @param status
 * @param page
 * @param pageSize
 */
@Schema(description = "套餐分页查询dto")
public record SetmealPageQueryDTO(

        @Schema(description = "分类id")
        Long categoryId,
        @Schema(description = "套餐名称")
        String name,
        @Schema(description = "套餐起售状态")
        Integer status,

        @Schema(description = "页码")
        @Positive(message = ValidMsg.PAGE_POSITIVE)
        Integer page,

        @Schema(description = "每页记录数")
        @Positive(message = ValidMsg.PAGE_SIZE_POSITIVE)
        Integer pageSize
) { }
