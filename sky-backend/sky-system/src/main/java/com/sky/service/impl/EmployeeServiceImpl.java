package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.sky.constant.*;
import com.sky.context.BaseContext;
import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.domain.dto.EditPasswordDTO;
import com.sky.domain.dto.EmployeeFormDTO;
import com.sky.domain.dto.EmployeePageQueryDTO;
import com.sky.domain.entity.Employee;
import com.sky.domain.vo.EmployeeLoginVO;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.CannotEditAdministerAccountException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.properties.JwtProperties;
import com.sky.service.EmployeeService;
import com.sky.utils.JWTUtil;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import org.springframework.util.ObjectUtils;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

/**
* @author 28927
* @description 针对表【employee(员工信息)】的数据库操作Service实现
* @createDate 2025-12-09 10:29:19
*/
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee>
    implements EmployeeService{

    @Resource
    private EmployeeMapper employeeMapper;
    @Resource
    private JwtProperties jwtProperties;
    /**
     * 新增一个员工
     * @param employeeFormDTO
     * @return
     */
    @Override
    @Transactional(rollbackFor = SQLException.class)
    public Long save(EmployeeFormDTO employeeFormDTO) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeFormDTO, employee, IgnoreFieldConstant.ID);
        employee.setStatus(StatusConstant.ENABLE);
        employee.setPassword(DigestUtils.md5DigestAsHex(PasswordConstant.DEFAULT_EMPLOYEE_PASSWORD.getBytes()));
        employeeMapper.insert(employee);
        return employee.getId();
    }

    /**
     * 编辑员工信息
     * @param employeeFormDTO
     * @return
     */
    @Override
    public int update(EmployeeFormDTO employeeFormDTO) {
        //普通员工不允许去修改管理员账号信息
        checkDtoIdPermission(employeeFormDTO.id());
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeFormDTO, employee);
        return employeeMapper.updateById(employee);
    }

    /**
     * 根据id查询员工
     * @param id
     * @return
     */
    @Override
    public Employee getEmployeeById(Long id) {
        checkDtoIdPermission(id);
        Employee employee = employeeMapper.selectById(id);
        //不存在就报账户未找到异常
        if(ObjectUtils.isEmpty(employee)){
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        return employee;
    }

    /**
     * 修改密码
     * @param editPasswordDTO
     * @return
     */
    @Override
    public int editPassword(EditPasswordDTO editPasswordDTO) {
        //普通员工不允许去修改管理员账号的密码
        checkDtoIdPermission(editPasswordDTO.empId());
        //1. 判断用户是否输入正确的旧密码
        String newPwd = null;
        String oldPassword = editPasswordDTO.oldPassword();
        String oldPwdByDigest = DigestUtils.md5DigestAsHex(oldPassword.getBytes());
        Employee employee = employeeMapper.selectOne(Wrappers.lambdaQuery(Employee.class)
                .eq(Employee::getId, editPasswordDTO.empId())
                .select(Employee::getId, Employee::getPassword));
        if (!oldPwdByDigest.equals(employee.getPassword())) {
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        //2. 加密新的密码
        newPwd = DigestUtils.md5DigestAsHex(editPasswordDTO.newPassword().getBytes());
        //3. 存入数据库
        employee.setId(editPasswordDTO.empId());
        employee.setPassword(newPwd);
        return employeeMapper.updateById(employee);
    }

    /**
     * 启用, 禁用员工账号
     * @param status
     * @param id
     * @return
     */
    @Override
    public int editStatus(Integer status, Long id) {
        checkDtoIdPermission(id);
        //1. 查找出对应的员工账号
        Employee employee = new Employee();
        //2. 修改员工的状态
        employee.setId(id);
        employee.setStatus(status);
        //3. 存入数据库
        return employeeMapper.updateById(employee);
    }

    /**
     * 员工分页查询
     * @param employeePageQueryDTO
     * @return
     */
    @Override
    public List<Employee> getByPage(EmployeePageQueryDTO employeePageQueryDTO) {

        //控制字段有没有姓名，
        boolean haveNameParam = !ObjectUtils.isEmpty(employeePageQueryDTO.name());

        PageHelper.startPage(employeePageQueryDTO.page(),employeePageQueryDTO.pageSize());
        List<Employee> employees = employeeMapper.selectList(Wrappers.lambdaQuery(Employee.class)
                .like(haveNameParam, Employee::getName, employeePageQueryDTO.name()));
        return employees;
    }

    /**
     * 管理端登陆
     * @param adminLoginUserDTO
     * @return token
     */
    @Override
    public EmployeeLoginVO login(AdminLoginUserDTO adminLoginUserDTO) {
        Employee employee = employeeMapper.selectEmployeeByUserName(adminLoginUserDTO.username());
        if (employee == null){
            //没找到直接返回用户不存在要注册
            throw new AccountNotFoundException(MessageConstant.ACCOUNT_NOT_FOUND);
        }
        //校验密码
        String unVerifiedPwd = DigestUtils.md5DigestAsHex(adminLoginUserDTO.password().getBytes());
        if(!unVerifiedPwd.equals(employee.getPassword())){
            throw new PasswordErrorException(MessageConstant.PASSWORD_ERROR);
        }
        //校验状态
        if(StatusConstant.DISABLE.equals(employee.getStatus())){
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }
        String token = JWTUtil.generate(Map.of(JwtClaimsConstant.EMP_ID, employee.getId()), jwtProperties.getAdminTtl(), jwtProperties.getAdminSecretKey());
        //vo
        EmployeeLoginVO vo = new EmployeeLoginVO();
        vo.setId(employee.getId());
        vo.setName(employee.getName());
        vo.setToken(token);
        vo.setUserName(employee.getUsername());
        return vo;
    }

    /**
     * 传入dto中的id,检查当前登陆的员工和要操作的id是否超管
     * @param dtoId 要对哪个员工操作的id
     */
    public static void checkDtoIdPermission(Long dtoId){
        //普通员工不允许去修改管理员账号的密码
        boolean isAdmin = BaseContext.getCurrentId().equals(AdminUserConstant.id);
        boolean isTryEditAdmin = dtoId.equals(AdminUserConstant.id);
        if (!isAdmin && isTryEditAdmin){
            throw new CannotEditAdministerAccountException(MessageConstant.CANNOT_EDIT_ADMIN_ACCOUNT);
        }
    }
}




