package com.sky.validation.validator;

import com.sky.exception.BaseException;
import com.sky.validation.annotation.ValidCategoryId;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CategoryIdValidator implements ConstraintValidator<ValidCategoryId, Long> {

    @Resource
    private ForeignKeyValidator foreignKeyValidator;

    @Override
    public boolean isValid(Long aLong, ConstraintValidatorContext context) {
        try{
            //校验category表是否含有当前id
            //校验当前id的status
            foreignKeyValidator.validCategoryId(aLong);
            return true;
        }catch(BaseException e){
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(e.getMessage())
                    .addConstraintViolation();
            return false;
        }
    }
}
