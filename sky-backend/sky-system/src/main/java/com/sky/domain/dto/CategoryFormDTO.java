package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import com.sky.validation.groups.UpdateCategoryGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

@Schema(description = "新增/修改分类dto")
public record CategoryFormDTO(
        @Schema(description = "分类id")
        @NotNull(groups = UpdateCategoryGroup.class, message = ValidMsg.NOT_NULL)
        Long id,

        @Schema(description = "分类名称")
        @NotNull(message = ValidMsg.NOT_NULL)
        String name,

        @Schema(description = "排序，按照升序排序")
        @NotNull(message = ValidMsg.NOT_NULL)
        Integer sort,

        @Schema(description = "分类类型：1为菜品分类，2为套餐分类")
        @Range(min = 1,max = 2, message = "type值只能是1或者2")
        @NotNull(message = ValidMsg.NOT_NULL)
        Integer type
) {
}
