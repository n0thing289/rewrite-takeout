package com.sky.config;


import com.sky.constant.Knife4jConstant;
import com.sky.interceptor.JwtAdminInterceptor;
import com.sky.interceptor.JwtUserInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Resource
    private JwtAdminInterceptor jwtAdminInterceptor;

    @Resource
    private JwtUserInterceptor jwtUserInterceptor;

    /**
     * 跨域配置，目前用不上，现在写的是默认的
     *
     * @param registry
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        WebMvcConfigurer.super.addCorsMappings(registry);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtAdminInterceptor)
                .addPathPatterns("/admin/**")
                .excludePathPatterns("/admin/employee/login");
        //拦截用户端请求
        registry.addInterceptor(jwtUserInterceptor)
                .addPathPatterns("/user/**")
                .excludePathPatterns("/user/user/login")
                .excludePathPatterns("/user/shop/status");
        //
//        .excludePathPatterns(Knife4jConstant.STATIC_WITHE_PATH_LIST)
//                //orther
//                .excludePathPatterns("/sky-admin-apidoc.html")
//                .excludePathPatterns("/sky-user-apidoc.html")
//                .excludePathPatterns("/actuator/**")
//                .excludePathPatterns("/ws/**");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(Knife4jConstant.STATIC_WITHE_PATH_LIST)
                .addResourceLocations(Knife4jConstant.STATIC_WITHE_LOCATION_LIST)
                .setCachePeriod(0);
    }
}