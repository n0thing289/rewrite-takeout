package com.sky.validation.annotation;

import com.sky.validation.validator.SetmealDishesValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 校验当前的setmealDishes中的菜品id是否存在且是否使用
 * 使用方法: 给dto中的setmealDishes字段注解上去，即可校验
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = SetmealDishesValidator.class)
public @interface ValidSetmealDishes {
    String message() default "菜品中含有无效值";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
