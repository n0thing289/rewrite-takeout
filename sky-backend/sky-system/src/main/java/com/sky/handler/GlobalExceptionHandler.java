package com.sky.handler;

import com.sky.result.AjaxResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    public AjaxResult hand;

    /**
     * 未捕获的异常在这里捕获
      * @param e
     * @return
     */
    @ExceptionHandler(Exception.class)
    public AjaxResult handleException(Exception e){
        return AjaxResult.error(e.getMessage(), e.toString());
    }
}
