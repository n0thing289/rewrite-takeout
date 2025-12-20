package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;

/**
 * 员工分页查询dto
 * @param name
 * @param page
 * @param pageSize
 */
@Schema(description = "员工分页查询dto")
public record EmployeePageQueryDTO(

        @Schema(description = "员工姓名")
        String name,

        @Schema(description = "页码")
        @Min(value = 1, message = "页码最小值从0开始")
        Integer page,

        @Schema(description = "每页记录数")
        @Min(value = 1, message = "每页记录数至少1条")
        Integer pageSize
) { }
