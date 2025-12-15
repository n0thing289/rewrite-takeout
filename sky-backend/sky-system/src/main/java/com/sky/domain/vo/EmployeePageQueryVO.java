package com.sky.domain.vo;

import com.sky.domain.entity.Employee;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;


@Schema(description = "员工分页查询vo")
public record EmployeePageQueryVO(

        @Schema(description = "总计")
        Long total,

        @Schema(description = "数据")
        List<Employee> records

) { }
