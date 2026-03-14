package com.sky.interceptor;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.sky.constant.JwtClaimsConstant;
import com.sky.context.BaseContext;
import com.sky.exception.TokenNotFoundException;
import com.sky.exception.TokenVerifyFailedException;
import com.sky.properties.JwtProperties;
import com.sky.utils.JWTUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class JwtUserInterceptor implements HandlerInterceptor {

    @Resource
    private JwtProperties jwtProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //判断当前拦截到的是Controller的方法还是其他资源
        if (!(handler instanceof HandlerMethod)) {
            //当前拦截到的不是动态方法，直接放行
            return true;
        }
        //拿到token
        String token = request.getHeader(jwtProperties.getUserTokenName());
        if (ObjectUtils.isEmpty(token)) {
            throw new TokenNotFoundException(request.getRequestURL() + "请求未携带" + jwtProperties.getUserTokenName() + "参数");
        }
        //验证token
        try {
            JWTUtil.verify(token, jwtProperties.getUserSecretKey());
        } catch (JWTVerificationException e) {
            throw new TokenVerifyFailedException(e.getMessage());
        }
        //获取claims, 解析到threadlocal中
        Map<String, Object> claims = JWTUtil.getClaims(token);
        String empIdStr = claims.get(JwtClaimsConstant.USER_ID).toString();
        BaseContext.setCurrentId(Long.parseLong(empIdStr));
        //考虑刷新token有效期(token续期)
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        HandlerInterceptor.super.afterCompletion(request, response, handler, ex);
    }
}
