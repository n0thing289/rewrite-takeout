package com.sky.validation.validator;

import com.sky.domain.entity.SetmealDish;
import com.sky.exception.BaseException;
import com.sky.validation.annotation.ValidSetmealDishes;
import jakarta.annotation.Resource;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
@Slf4j
public class SetmealDishesValidator implements ConstraintValidator<ValidSetmealDishes, List<SetmealDish>> {

    @Resource
    private ForeignKeyValidator foreignKeyValidator;

    @Override
    public boolean isValid(List<SetmealDish> setmealDishes, ConstraintValidatorContext context) {
        try{
            foreignKeyValidator.validSetmealDishes(setmealDishes);
            return true;
        }catch (BaseException e){
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(e.getMessage())
                    .addConstraintViolation();
            return false;
        }
    }
}
