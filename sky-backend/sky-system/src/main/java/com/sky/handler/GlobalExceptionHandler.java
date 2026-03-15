package com.sky.handler;

import com.sky.constant.MessageConstant;
import com.sky.exception.BaseException;
import com.sky.result.Result;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLIntegrityConstraintViolationException;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
@Hidden
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     * @param e
     * @return
     */
    @ExceptionHandler(BaseException.class)
    public Result<?> handleBaseException(BaseException e){
//        System.out.println(111);
        return Result.error(e.getMessage());
    }

    /**
     * 捕获控制器层-方法参数校验不通过的异常
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleMethodArgumentNotValidException(MethodArgumentNotValidException e, HttpServletRequest request){
        Map<String, String> result = new HashMap<>();
        BindingResult bindingResult = e.getBindingResult();//从异常对象中获取验证结果
        log.error("请求[ {} ] {} 的参数校验发生错误", request.getMethod(), request.getRequestURL());
        log.error("此错误入参: {}", e.getTarget());
        for (ObjectError objectError : bindingResult.getAllErrors()) {//获取所以的验证错误
            FieldError fieldError = (FieldError) objectError;
            log.error("参数 {} = {} 校验错误：{}", fieldError.getField(), fieldError.getRejectedValue(), fieldError.getDefaultMessage());
            result.put(fieldError.getField(), fieldError.getDefaultMessage());
        }
        return Result.error(MessageConstant.PARAM_VALID_FAIL, result);
    }

    /**
     * 未捕获的异常在这里捕获
      * @param e
     * @return
     */
    @ExceptionHandler(Exception.class)
    public Result<?> handleUnknownException(Exception e) {
        e.printStackTrace();
        log.warn(e.getMessage());
        return Result.error(MessageConstant.UNKNOWN_ERROR+": "+e.getMessage());
    }

    /**
     * category表中name字段是索引，不允许重复！
     * @return
     */
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public Result<?> handleCategoryNameDuplicateException(Exception e){
        log.warn(e.getMessage());
        return Result.error(MessageConstant.CURRENT_FIELD_NOT_DUPLICATE);
    }

    /**
     * 主键id不允许重复
     * @param e
     * @return
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<?> handleDuplicateKeyException(Exception e){
        log.warn(e.getMessage());
        return Result.error(e.getMessage());
    }
}
