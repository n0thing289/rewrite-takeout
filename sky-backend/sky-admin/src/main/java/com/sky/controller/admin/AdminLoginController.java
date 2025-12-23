package com.sky.controller.admin;

import com.sky.context.BaseContext;
import com.sky.domain.dto.AdminLoginUserDTO;
import com.sky.result.ApiResult;
import com.sky.service.sys.AdminLoginService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 员工登陆
 */
@RestController
@RequestMapping("/admin/employee")
@Tag(name = "员工登陆", description = "员工登陆接口")
@Slf4j
public class AdminLoginController {

    @Resource
    private AdminLoginService adminLoginService;

    /**
     * 登录
     * @param adminLoginUserDTO
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "登录")
    public ApiResult<String> login(@RequestBody AdminLoginUserDTO adminLoginUserDTO){
        log.info("用户登陆: " + adminLoginUserDTO);
        String token = adminLoginService.login(adminLoginUserDTO);
        return ApiResult.success(null,token);
    }

    /**
     * 退出登录
     * @return
     */
    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public ApiResult<?> logOut(){
        log.info("用户登出: " + BaseContext.getCurrentId());
        return ApiResult.success();
    }
}
