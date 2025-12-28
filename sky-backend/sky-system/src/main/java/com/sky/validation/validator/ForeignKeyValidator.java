package com.sky.validation.validator;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.constant.StatusConstant;
import com.sky.domain.entity.Category;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.SetmealDish;
import com.sky.exception.ForeignKeyException;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class ForeignKeyValidator {

    @Resource
    private DishMapper dishMapper;
    @Resource
    private CategoryMapper categoryMapper;
    @Resource
    private SetmealMapper setmealMapper;


    /**
     * 校验category表是否含有当前id
     * 校验当前id的status
     * @param setmealId
     */
    public void validSetmealId(Long setmealId) {
        Setmeal setmeal = setmealMapper.selectOne(Wrappers.lambdaQuery(Setmeal.class)
                .select(Setmeal::getId, Setmeal::getStatus)
                .eq(Setmeal::getId, setmealId));
        if (setmeal == null || setmeal.getStatus().equals(StatusConstant.DISABLE)) {
            throw new ForeignKeyException("无效套餐id: " + setmealId);
        }
    }


    /**
     * 校验category表是否含有当前id
     * 校验当前id的status
     *
     * @param categoryId
     */
    public void validCategoryId(Long categoryId) {
        //校验category表是否含有当前id
        Category category = categoryMapper.selectOne(Wrappers.lambdaQuery(Category.class)
                .select(Category::getId, Category::getStatus)
                .eq(Category::getId, categoryId));
        //校验当前id的status
        if (category == null || category.getStatus().equals(StatusConstant.DISABLE)) {
            throw new ForeignKeyException("无效分类id: " + categoryId);
        }
    }

    /**
     * 校验SetmealFormDTO的List<SetmealDish> setmealDishes,
     * 批量校验List<SetmealDish> dto中的菜品id是否存在且状态可用
     * @param setmealDishes
     */
    public void validSetmealDishes(List<SetmealDish> setmealDishes) {
        //dtp的菜品id列表
        List<Long> dishIds = setmealDishes.stream().map(SetmealDish::getDishId).toList();
        //查询
        List<Dish> dishes = dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .select(Dish::getId, Dish::getStatus, Dish::getName)
                .in(Dish::getId, dishIds));
        //真实的菜品id
        List<Long> dishIdsByDb = dishes
                .stream()
                .map(Dish::getId)
                .toList();
        //校验出不存在的菜品id
        List<Long> invalidIds = dishIds.stream()
                .filter(dishId -> !dishIdsByDb.contains(dishId))
                .toList();
        //校验出未启用的菜品
        List<Dish> unableDishes = dishes.stream()
                .filter(dish -> dish.getStatus().equals(StatusConstant.DISABLE))
                .toList();
        //违法id列表不为空说明有非法菜品id！抛异常
        if (!ObjectUtils.isEmpty(invalidIds)) {
            throw new ForeignKeyException("不存在的菜品id: " + invalidIds);
        }
        //未启用的菜品列表不为空，抛异常
        if (!ObjectUtils.isEmpty(unableDishes)) {
            ArrayList<Map<String, ?>> unableDishes_simply = new ArrayList<>();
            unableDishes.forEach(dish -> {
                unableDishes_simply.add(Map.of(
                        "id", dish.getId(),
                        "status", dish.getStatus(),
                        "name", dish.getName()));
            });
            throw new ForeignKeyException("未启用的菜品: " + unableDishes_simply);
        }
    }
}
