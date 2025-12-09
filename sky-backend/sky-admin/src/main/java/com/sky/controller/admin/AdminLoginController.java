package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.result.AjaxResult;
import com.sky.service.sys.AdminLoginService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/employee")
public class AdminLoginController {

    @Resource
    private AdminLoginService adminLoginService;

    @PostMapping("/login")
    public AjaxResult login(@RequestBody AdminLoginUserDTO adminLoginUserDTO){
        System.out.println(adminLoginUserDTO);
        String token = adminLoginService.login(adminLoginUserDTO);
        return AjaxResult.success(token);
    }
}
