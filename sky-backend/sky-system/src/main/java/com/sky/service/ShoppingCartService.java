package com.sky.service;

import com.sky.domain.dto.ShoppingCartFormDTO;
import com.sky.domain.entity.ShoppingCart;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author 28927
* @description 针对表【shopping_cart(购物车)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface ShoppingCartService extends IService<ShoppingCart> {

    /**
     * 添加购物车
     * @param dto
     */
    void add(ShoppingCartFormDTO dto);

    /**
     * 删除购物车中一个商品
     * @param dto
     */
    void deleteOne(ShoppingCartFormDTO dto);

    /**
     * 清空当前用户的购物车
     */
    void cleanByCurrentUserId();

    /**
     * 查看当前用户的购物车数据
     * @return
     */
    List<ShoppingCart> listByCurrentUserId();

}
