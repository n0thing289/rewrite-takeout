package com.sky.aspect;


import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LogAspect {
    //定义切点
    @Pointcut(value = "@within(org.springframework.web.bind.annotation.RestController) || @within(org.springframework.stereotype.Controller)")
    public void aopWebLog() {
    }

    //使用环绕通知
    @Around("aopWebLog()")
    public Object myLogger(ProceedingJoinPoint pjp) throws Throwable {
        long startTime = System.currentTimeMillis();
        //使用ServletRequestAttributes请求上下文获取方法更多
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        HttpServletRequest request = attributes.getRequest();
        String className = pjp.getSignature().getDeclaringTypeName();//全限定类名
        String methodName = pjp.getSignature().getName();//方法名
        //获取knife4j @Operation注解的summary值
        String summary = getSummaryOfOperation(pjp);//knife4j注解上的summary值
        String uri = request.getRequestURI();
        //使用数组来获取参数
        Object[] array = pjp.getArgs();
        //执行函数前打印日志
        log.info("调用<{}>前: uri={}, className={}:{}, 传递的参数为: {}", summary, uri, className, methodName, Arrays.toString(array));
        //log.info("URL: {}", request.getRequestURL().toString());
        //log.info("IP地址: {}", request.getRemoteAddr());
        //调用整个目标函数执行
        Object obj = pjp.proceed();
        //执行函数后打印日志
        log.info("调用<{}>后: uri={}, className={}:{}, 返回值为: {} 耗时: {}ms ", summary, uri, className, methodName, obj, System.currentTimeMillis() - startTime);
        return obj;
    }


    public static String getSummaryOfOperation(ProceedingJoinPoint pjp) {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        Method targetMethod = signature.getMethod();
        Operation operation = targetMethod.getAnnotation(Operation.class);
        if (operation != null) {
            if (!ObjectUtils.isEmpty(operation.summary()))
                return operation.summary();
        }
        return "";
    }

    /**
     * Arrays.toString(arr)会遍历里面的元素，并且调用的是元素的.toString, 这样比较方便，但是会额外多一对[]
     *
     * @param args
     * @return
     */
    public static String getArgsByArray(Object[] args) {
        String s = Arrays.toString(args);

        return s.substring(1, s.length() - 1);
    }
}
