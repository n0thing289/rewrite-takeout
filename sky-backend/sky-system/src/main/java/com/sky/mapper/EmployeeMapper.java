package com.sky.mapper;

import com.sky.domain.entity.Employee;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author 28927
* @description 针对表【employee(员工信息)】的数据库操作Mapper
* @createDate 2025-12-09 10:29:19
* @Entity com.sky.domain.entity.Employee
*/
public interface EmployeeMapper extends BaseMapper<Employee> {

    Employee selectEmployeeByUserName(String username);
}




