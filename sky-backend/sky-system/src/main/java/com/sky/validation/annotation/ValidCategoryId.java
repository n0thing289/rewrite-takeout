package com.sky.validation.annotation;

import com.sky.validation.validator.CategoryIdValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 校验当前的categoryId是否存在且是否使用
 * 使用方法: 给dto中的categoryId字段注解上去，即可校验
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = CategoryIdValidator.class)
public @interface ValidCategoryId {
    String message() default "分类ID无效";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
