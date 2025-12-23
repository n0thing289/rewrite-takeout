package com.sky.controller.admin;

import com.github.pagehelper.Page;
import com.sky.domain.dto.EditPasswordDTO;
import com.sky.domain.dto.EmployeeFormDTO;
import com.sky.domain.dto.EmployeePageQueryDTO;
import com.sky.domain.entity.Employee;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.result.ApiResult;
import com.sky.service.EmployeeService;
import com.sky.validation.groups.UpdateEmployeeGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 员工管理
 */
@RestController
@RequestMapping("/admin/employee")
@Tag(name = "员工管理")
@Slf4j
public class EmployeeController {

    @Resource
    private EmployeeService employeeService;

    /**
     * 新增员工
     *
     * @param employeeFormDTO
     * @return
     */
    @PostMapping
    @Operation(summary = "新增员工")
    public ApiResult<Long> addEmployee(@RequestBody @Validated EmployeeFormDTO employeeFormDTO) {
        log.info("新增员工: employeeFormDTO={}", employeeFormDTO);
        Long id = employeeService.save(employeeFormDTO);
        return ApiResult.success(null, id);
    }


    /**
     * 编辑员工信息
     *
     * @param employeeFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "编辑员工信息")
    public ApiResult<?> updateEmploye
    (
            @RequestBody
            @Validated(value = UpdateEmployeeGroup.class)
                    EmployeeFormDTO employeeFormDTO
    ) {
        log.info("编辑员工信息: {}", employeeFormDTO);
        employeeService.update(employeeFormDTO);
        return ApiResult.success();
    }

    /**
     * 根据id查询员工
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(
            summary = "根据id查询员工",
            parameters = @Parameter(name = "id", description = "员工id")
    )
    public ApiResult<Employee> getEmployeeById(@PathVariable Long id) {
        log.info("根据id查询员工: id={}",id);
        Employee employee = employeeService.getEmployeeById(id);

        return ApiResult.success(null, employee);
    }

    /**
     * 修改密码
     *
     * @param editPasswordDTO
     * @return
     */
    @PutMapping("/editPassword")
    @Operation(summary = "修改密码")
    public ApiResult<Integer> editPassword(@RequestBody @Validated EditPasswordDTO editPasswordDTO) {
        log.info("修改密码: {}", editPasswordDTO);
        int updateRow = employeeService.editPassword(editPasswordDTO);
        return ApiResult.success(null, updateRow);
    }


    /**
     * 启用,禁用员工账号
     *
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(
            summary = "启用,禁用员工账号",
            parameters = {
                    @Parameter(name = "status", description = "状态，1为启用 0为禁用"),
                    @Parameter(name = "id", description = "员工id")
            })
    public ApiResult<Integer> editStatus(
            @PathVariable Integer status,
            @RequestParam Long id
    ) {
        log.info("启用,禁用员工账号: status={},id={}",status,id);
        int updateRow = employeeService.editStatus(status, id);
        return ApiResult.success(null, updateRow);
    }


    /**
     * 员工分页查询
     *
     * @param employeePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "员工分页查询")
    public ApiResult<BasePageQueryVO<Employee>> page(@Validated EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("员工分页查询: {}", employeePageQueryDTO);
        Page<Employee> employees = (Page<Employee>) employeeService.getByPage(employeePageQueryDTO);
        BasePageQueryVO<Employee> vo = new BasePageQueryVO<>(employees.getTotal(),
                employees);
        return ApiResult.success(null, vo);
    }
}
