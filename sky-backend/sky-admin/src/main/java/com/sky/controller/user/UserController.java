package com.sky.controller.user;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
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
     *
     * @param map
     * @return
     */
    @PostMapping("/login")
    @Operation(summary = "c端用户登陆")
    public Result<?> login(@RequestBody Map<String, String> map) {
        UserLoginVO vo = userServiceImpl.login(map.get("code"));
        Map<String, Object> hashMap = Map.of(
                "deliveryFee", 6,
                "shopName", "小店",
                "shopId", "999",
                "shopAddress", "广东省佛山市高明区荷城街道江湾广场沙县小吃");
        JSONObject json = (JSONObject) JSON.toJSON(vo);
        json.putAll(hashMap);
        return Result.success(null, json);
    }

    /**
     * 退出
     *
     * @return
     */
    @PostMapping("/logout")
    @Operation(summary = "退出")
    public Result<?> logout() {
        return Result.success();
    }
}
