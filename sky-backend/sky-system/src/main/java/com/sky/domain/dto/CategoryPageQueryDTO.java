package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Positive;

@Schema(description = "分类分页查询dto")
public record CategoryPageQueryDTO(

        @Schema(description = "分类名称")
        String name,

        @Schema(description = "分类类型：1为菜品分类，2为套餐分类")
        Integer type,

        @Schema(description = "页码")
        @Positive(message = ValidMsg.PAGE_POSITIVE)
        Integer page,

        @Schema(description = "每页记录数")
        @Positive(message = ValidMsg.PAGE_SIZE_POSITIVE)
        Integer pageSize
) {
}
