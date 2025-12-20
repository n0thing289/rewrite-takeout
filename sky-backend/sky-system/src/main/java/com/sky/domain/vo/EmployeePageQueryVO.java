package com.sky.domain.vo;

import com.sky.domain.entity.Employee;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Schema(description = "员工分页查询vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Deprecated
public class EmployeePageQueryVO {
    @Schema(description = "总计")
    private Long total;

    @Schema(description = "数据")
    private List<Employee> records;
}


