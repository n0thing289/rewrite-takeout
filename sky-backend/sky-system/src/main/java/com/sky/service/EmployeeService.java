package com.sky.service;

import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.domain.dto.EditPasswordDTO;
import com.sky.domain.dto.EmployeeFormDTO;
import com.sky.domain.dto.EmployeePageQueryDTO;
import com.sky.domain.entity.Employee;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.domain.vo.EmployeeLoginVO;

import java.util.List;

/**
* @author 28927
* @description 针对表【employee(员工信息)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface EmployeeService extends IService<Employee> {

    Long save(EmployeeFormDTO employeeFormDTO);

    int update(EmployeeFormDTO employeeFormDTO);

    Employee getEmployeeById(Long id);

    int editPassword(EditPasswordDTO editPasswordDTO);

    int editStatus(Integer status, Long id);

    List<Employee> getByPage(EmployeePageQueryDTO employeePageQueryDTO);

    /**
     * 员工登陆
     * @param adminLoginUserDTO
     * @return
     */
    EmployeeLoginVO login(AdminLoginUserDTO adminLoginUserDTO);
}
