package com.sky.validation.validator;

import com.sky.exception.BaseException;
import com.sky.validation.annotation.ValidSetmealId;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class SetmealIdValidator implements ConstraintValidator<ValidSetmealId, Long> {

    @Resource
    private ForeignKeyValidator foreignKeyValidator;

    public boolean isValid(Long setmealId, ConstraintValidatorContext context) {
        try{
            foreignKeyValidator.validSetmealId(setmealId);
            return true;
        }catch (BaseException e){
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(e.getMessage())
                    .addConstraintViolation();
            return false;
        }
    }
}
