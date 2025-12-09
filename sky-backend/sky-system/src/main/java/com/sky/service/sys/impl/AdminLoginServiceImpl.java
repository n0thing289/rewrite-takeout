package com.sky.service.sys.impl;

import com.sky.constant.JWTProperties;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.domain.entity.Employee;
import com.sky.exception.AccountLockedException;
import com.sky.exception.AccountNotFoundException;
import com.sky.exception.PasswordErrorException;
import com.sky.mapper.EmployeeMapper;
import com.sky.service.sys.AdminLoginService;
import com.sky.utils.JWTUtil;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

import java.util.Map;

@Service
public class AdminLoginServiceImpl implements AdminLoginService {

    @Resource
    private EmployeeMapper employeeMapper;

    /**
     * 管理端登陆
     * @param adminLoginUserDTO
     * @return token
     */
    @Override
    public String login(AdminLoginUserDTO adminLoginUserDTO) {

        Employee employee = employeeMapper.selectEmployeeByUserName(adminLoginUserDTO.username());
        System.out.println(employee);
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
        if(employee.getStatus().intValue() == StatusConstant.DISABLE.intValue()){
            throw new AccountLockedException(MessageConstant.ACCOUNT_LOCKED);
        }
        return JWTUtil.generate(Map.of(JWTProperties.EMP_ID, employee.getId()));
    }
}
