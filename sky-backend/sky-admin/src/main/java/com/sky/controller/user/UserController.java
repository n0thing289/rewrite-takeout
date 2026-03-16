package com.sky.controller.user;

import com.sky.domain.vo.UserLoginVO;
import com.sky.result.Result;
import com.sky.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user/user")
@Slf4j
@Tag(name = "c端用户接口")
public class UserController {

    @Resource
    private UserService userServiceImpl;

    /**
     * c端用户登录，参数为code 微信授权码
     * @param map
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "c端用户登陆")
    public Result<?> login(@RequestBody Map<String,String> map){
        UserLoginVO vo = userServiceImpl.login(map.get("code"));
        return Result.success(vo);
    }

    /**
     * 退出
     * @return
     */
    @PostMapping("/logout")
    @Operation(summary = "退出")
    public Result<?> logout(){
        return Result.success();
    }
}
