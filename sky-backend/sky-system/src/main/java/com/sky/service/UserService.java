package com.sky.service;

import com.sky.domain.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.domain.vo.UserLoginVO;

/**
* @author 28927
* @description 针对表【user(用户信息)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface UserService extends IService<User> {

    /**
     * 登陆
     * @param code 微信授权码
     * @return
     */
    UserLoginVO login(String code);
}
