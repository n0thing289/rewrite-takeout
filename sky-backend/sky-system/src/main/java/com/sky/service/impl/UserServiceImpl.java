package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sky.constant.JwtClaimsConstant;
import com.sky.constant.MessageConstant;
import com.sky.domain.entity.User;
import com.sky.domain.vo.UserLoginVO;
import com.sky.domain.vo.WechatLoginVO;
import com.sky.exception.LoginFailedException;
import com.sky.mapper.UserMapper;
import com.sky.properties.JwtProperties;
import com.sky.properties.WXProperties;
import com.sky.service.UserService;
import com.sky.utils.JWTUtil;
import jakarta.annotation.Resource;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

/**
 * @author 28927
 * @description 针对表【user(用户信息)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
        implements UserService {

    @Resource
    private UserMapper userMapper;

    @Resource
    private JwtProperties jwtProperties;

    @Resource
    private WXProperties wxProperties;

    /**
     * 登陆
     *
     * @param code 微信授权码
     * @return
     */
    @Override
    public UserLoginVO login(String code) {
        //调用wx接口服务获得当前用户的openid
        WechatLoginVO loginVO = getLoginVOByCode(code);
        UserLoginVO vo = new UserLoginVO();
        //判断openid是否为空，为空表示登陆失败
        if (ObjectUtils.isEmpty(loginVO.getOpenid())) {
            throw new LoginFailedException(MessageConstant.LOGIN_FAILED);
        }
        //判断是否是新用户
        User user = userMapper.selectOne(Wrappers.lambdaQuery(User.class)
                .eq(User::getOpenid, loginVO.getOpenid()));
        if (ObjectUtils.isEmpty(user)) {
            //新用户就完成注册
            user = new User();
            user.setOpenid(loginVO.getOpenid());
            userMapper.insert(user);
        }
        //vo
        vo.setId(user.getId());
        vo.setOpenid(user.getOpenid());
        String token = JWTUtil.generate(Map.of(JwtClaimsConstant.USER_ID, user.getId()), jwtProperties.getUserTtl(), jwtProperties.getUserSecretKey());
        vo.setToken(token);
        return vo;
    }

    /**
     * 获得wx登陆的返回值
     * login方法中抽离出来的
     *
     * @param code
     * @return
     */
    private WechatLoginVO getLoginVOByCode(String code) {
        CloseableHttpClient client = null;
        CloseableHttpResponse response = null;
        try {
            client = HttpClientBuilder.create().build();
            String requestUrl = String.format("https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=%s",
                    wxProperties.getAppid(), wxProperties.getSecret(), code, "authorization_code");
            HttpGet request = new HttpGet(requestUrl);
            response = client.execute(request);
            InputStream content = response.getEntity().getContent();
            return new ObjectMapper().readValue(content, WechatLoginVO.class);
        } catch (Exception e) {
            throw new RuntimeException(MessageConstant.LOGIN_FAILED);
        } finally {
            if (client != null) {
                try {
                    client.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (response != null) {
                try {
                    response.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}




