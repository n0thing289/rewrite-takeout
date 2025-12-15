package com.sky.interceptor;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.sky.properties.JWTProperties;
import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.exception.TokenNotFoundException;
import com.sky.exception.TokenVerifyFailedException;
import com.sky.utils.JWTUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class JWTInterceptor implements HandlerInterceptor {

    private static final String SECRET_KEY = JWTProperties.SECRET_KEY;
    private static final String HeaderField = "Authorization";

    /**
     * 拦截请求，校验token
     * @param request
     * @param response
     * @param handler
     * @return
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //拿到token
        String token = request.getHeader(HeaderField);
        if(ObjectUtils.isEmpty(token)){
            throw new TokenNotFoundException(MessageConstant.USER_NOT_LOGIN);
        }
        //验证token
        try{
            JWTUtil.verify(token);
        }catch (JWTVerificationException e){
            throw new TokenVerifyFailedException(e.getMessage());
        }
        //获取claims, 解析到threadlocal中
        Map<String, Object> claims = JWTUtil.getClaims(token);
        Long empId = Long.parseLong(claims.get(JWTProperties.EMP_ID).toString());
        BaseContext.setCurrentId(empId);
        //TODO 考虑刷新token有效期(token续期)
        return true;
    }

    /**
     * 请求完成，清理threadLocal
     * @param request
     * @param response
     * @param handler
     * @param ex
     * @throws Exception
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        //System.out.println(BaseContext.getCurrentId());
        BaseContext.removeCurrentId();
    }
}
