package com.sky.config;


import com.sky.constant.Knife4jConstant;
import com.sky.interceptor.JwtAdminInterceptor;
import com.sky.interceptor.JwtUserInterceptor;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.convert.converter.Converter;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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

    /**
     * 配置knife4j的静态资源配置
     * @param registry
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler(Knife4jConstant.STATIC_WITHE_PATH_LIST)
                .addResourceLocations(Knife4jConstant.STATIC_WITHE_LOCATION_LIST)
                .setCachePeriod(0);
    }

    /**
     * 注册LocalDateTime字符串转换器
     */
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(stringToLocalDateTimeConverter());
    }

    /**
     * 处理query参数上的日期转换
     * 定义转换器：将"yyyy-MM-dd HH:mm:ss"字符串转为LocalDateTime
     */
    @Bean
    public Converter<String, LocalDateTime> stringToLocalDateTimeConverter() {
        return new Converter<String, LocalDateTime>() {
            @Override
            public LocalDateTime convert(String source) {
                // 空值处理：避免前端不传值时转换报错
                if (source == null || source.trim().isEmpty()) {
                    return null;
                }
                // 指定前端传递的日期格式
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                return LocalDateTime.parse(source, formatter);
            }
        };
    }
}