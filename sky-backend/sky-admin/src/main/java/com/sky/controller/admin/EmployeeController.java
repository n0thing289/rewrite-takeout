package com.sky.controller.admin;

import com.github.pagehelper.Page;
import com.sky.context.BaseContext;
import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.domain.dto.EditPasswordDTO;
import com.sky.domain.dto.EmployeeFormDTO;
import com.sky.domain.dto.EmployeePageQueryDTO;
import com.sky.domain.entity.Employee;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.result.Result;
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
     * 登录
     * @param adminLoginUserDTO
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "登录")
    public Result<String> login(@RequestBody AdminLoginUserDTO adminLoginUserDTO){
        log.info("用户登陆: " + adminLoginUserDTO);
        String token = employeeService.login(adminLoginUserDTO);
        return new Result<>(1,null, token);
    }

    /**
     * 退出登录
     * @return
     */
    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public Result<?> logOut(){
        log.info("用户登出: " + BaseContext.getCurrentId());
        return Result.success();
    }

    /**
     * 新增员工
     *
     * @param employeeFormDTO
     * @return
     */
    @PostMapping
    @Operation(summary = "新增员工")
    public Result<Long> addEmployee(@RequestBody @Validated EmployeeFormDTO employeeFormDTO) {
        log.info("新增员工: employeeFormDTO={}", employeeFormDTO);
        Long id = employeeService.save(employeeFormDTO);
        return Result.success(null, id);
    }


    /**
     * 编辑员工信息
     *
     * @param employeeFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "编辑员工信息")
    public Result<?> updateEmploye
    (
            @RequestBody
            @Validated(value = UpdateEmployeeGroup.class)
                    EmployeeFormDTO employeeFormDTO
    ) {
        log.info("编辑员工信息: {}", employeeFormDTO);
        employeeService.update(employeeFormDTO);
        return Result.success();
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
    public Result<Employee> getEmployeeById(@PathVariable Long id) {
        log.info("根据id查询员工: id={}",id);
        Employee employee = employeeService.getEmployeeById(id);

        return Result.success(null, employee);
    }

    /**
     * 修改密码
     *
     * @param editPasswordDTO
     * @return
     */
    @PutMapping("/editPassword")
    @Operation(summary = "修改密码")
    public Result<Integer> editPassword(@RequestBody @Validated EditPasswordDTO editPasswordDTO) {
        log.info("修改密码: {}", editPasswordDTO);
        int updateRow = employeeService.editPassword(editPasswordDTO);
        return Result.success(null, updateRow);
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
    public Result<Integer> editStatus(
            @PathVariable Integer status,
            @RequestParam Long id
    ) {
        log.info("启用,禁用员工账号: status={},id={}",status,id);
        int updateRow = employeeService.editStatus(status, id);
        return Result.success(null, updateRow);
    }


    /**
     * 员工分页查询
     *
     * @param employeePageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "员工分页查询")
    public Result<BasePageQueryVO<Employee>> page(@Validated EmployeePageQueryDTO employeePageQueryDTO) {
        log.info("员工分页查询: {}", employeePageQueryDTO);
        Page<Employee> employees = (Page<Employee>) employeeService.getByPage(employeePageQueryDTO);
        BasePageQueryVO<Employee> vo = new BasePageQueryVO<>(employees.getTotal(),
                employees);
        return Result.success(null, vo);
    }
}
