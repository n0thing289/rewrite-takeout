package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sky.context.BaseContext;
import com.sky.domain.dto.ShoppingCartFormDTO;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.ShoppingCart;
import com.sky.exception.BaseException;
import com.sky.mapper.ShoppingCartMapper;
import com.sky.service.DishService;
import com.sky.service.SetmealService;
import com.sky.service.ShoppingCartService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author 28927
 * @description 针对表【shopping_cart(购物车)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
public class ShoppingCartServiceImpl extends ServiceImpl<ShoppingCartMapper, ShoppingCart>
        implements ShoppingCartService {

    @Resource
    private DishService dishServiceImpl;
    @Resource
    private SetmealService setmealServiceImpl;
    @Resource
    private ShoppingCartMapper shoppingCartMapper;

    /**
     * 添加购物车
     *
     * @param dto
     */
    @Override
    public void add(ShoppingCartFormDTO dto) {
        Serializable dishId = dto.dishId();
        Serializable setmealId = dto.setmealId();
        if (dishId == null && setmealId == null) {
            throw new BaseException("请选择要加购的菜品或套餐");
        }
        Long userId = BaseContext.getCurrentId();
        //查询所需要的数据
        ShoppingCart cartOfDB = shoppingCartMapper.selectOne(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, userId)
                .eq(dishId != null, ShoppingCart::getDishId, dishId)
                .eq(setmealId != null, ShoppingCart::getSetmealId, setmealId));
        Dish dish = null;
        if (dishId != null) dish = dishServiceImpl.getById(dishId);
        Setmeal setmeal = null;
        if (setmealId != null) setmeal = setmealServiceImpl.getById(setmealId);
        //开始判断
        if (cartOfDB == null) {//说明数据库没有，这次属于第一次添加
            //构造要插入的购物车对象
            ShoppingCart cart = new ShoppingCart();
            BeanUtils.copyProperties(dto, cart);
            //查询菜品或者套餐
            if (dish != null) {
                cart.setName(dish.getName());
                cart.setImage(dish.getImage());
                cart.setUserId(userId);
                cart.setNumber(1);
                cart.setAmount(dish.getPrice());
            } else if (setmeal != null) {
                cart.setName(setmeal.getName());
                cart.setImage(setmeal.getImage());
                cart.setUserId(userId);
                cart.setNumber(1);
                cart.setAmount(setmeal.getPrice());
            }
            //insert
            shoppingCartMapper.insert(cart);
        } else {//数据库中已经有重复的一个购物车了，只需要修改number和金额
            Integer newNumber = cartOfDB.getNumber() + 1;
            BigDecimal newAmount = getUnitPrice(dish, setmeal).multiply(new BigDecimal(newNumber));
            cartOfDB.setNumber(newNumber);
            cartOfDB.setAmount(newAmount);
            //update
            shoppingCartMapper.updateById(cartOfDB);
        }
    }

    /**
     * 删除购物车中一个商品
     *
     * @param dto
     */
    @Override
    public void deleteOne(ShoppingCartFormDTO dto) {
        if (dto.dishId() == null && dto.setmealId() == null) {
            throw new BaseException("请选择要加购的菜品或套餐");
        }
        //首先进行一次查询，如果没有，不删除并跑错
        ShoppingCart cartOfDB = shoppingCartMapper.selectOne(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, BaseContext.getCurrentId())
                .eq(dto.dishId() != null, ShoppingCart::getDishId, dto.dishId())
                .eq(dto.setmealId() != null, ShoppingCart::getSetmealId, dto.setmealId()));
        if (cartOfDB == null) {
            throw new BaseException("没有这条购物车记录却尝试删除 dto=" + dto);
        }
        //如果只有一个那么直接删掉这条记录
        if(cartOfDB.getNumber() == 1){
            shoppingCartMapper.deleteById(cartOfDB);
        }else if(cartOfDB.getNumber() > 1){
            //如果number>1 我们就要去改这条购物车记录的number和价格
            Dish dish = null;
            Setmeal setmeal = null;
            if (cartOfDB.getDishId() != null) dish = dishServiceImpl.getById((Serializable) cartOfDB.getDishId());
            if (cartOfDB.getSetmealId() != null) setmeal = setmealServiceImpl.getById((Serializable) cartOfDB.getSetmealId());
            int newNumber = cartOfDB.getNumber() - 1;
            BigDecimal newAmount = getUnitPrice(dish, setmeal).multiply(new BigDecimal(newNumber));
            cartOfDB.setNumber(newNumber);
            cartOfDB.setAmount(newAmount);
            shoppingCartMapper.updateById(cartOfDB);
        }

    }

    /**
     * 清空当前用户的购物车
     */
    @Override
    public void cleanByCurrentUserId() {
        //删除当前用户的所有购物车记录
        shoppingCartMapper.delete(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, BaseContext.getCurrentId()));
    }

    /**
     * 查看当前用户的购物车数据
     *
     * @return
     */
    @Override
    public List<ShoppingCart> listByCurrentUserId() {
        return shoppingCartMapper.selectList(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, BaseContext.getCurrentId()));
    }

    /**
     * 获得dish或者setmeal的价格
     *
     * @return
     */
    private BigDecimal getUnitPrice(Dish dish, Setmeal setmeal) {
        if (dish != null) {
            return dish.getPrice();
        } else if (setmeal != null) {
            return setmeal.getPrice();
        }
        return BigDecimal.ZERO;
    }
}




