package com.sky.controller.user;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.context.BaseContext;
import com.sky.domain.dto.ShoppingCartFormDTO;
import com.sky.domain.entity.ShoppingCart;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Tag(name = "C端-购物车接口")
@Slf4j
public class ShoppingCartController {

    @Resource
    private ShoppingCartService shoppingCartServiceImpl;

    /**
     * 添加购物车
     * @param dto
     * @return
     */
    @PostMapping("/add")
    @Operation(summary = "添加购物车")
    public Result<?> add(@RequestBody ShoppingCartFormDTO dto){
        shoppingCartServiceImpl.add(dto);
        return Result.success();
    }

    /**
     * 查看购物车
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "查看购物车")
    public Result<?> list(){
        List<ShoppingCart> shoppingCartList = shoppingCartServiceImpl.list(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, BaseContext.getCurrentId()));
        return Result.success(shoppingCartList);
    }


    /**
     * 删除购物车中一个商品
     * @param dto
     * @return
     */
    @PostMapping("/sub")
    @Operation(summary = "删除购物车中一个商品")
    public Result<?> deleteOne(@RequestBody ShoppingCartFormDTO dto){
        shoppingCartServiceImpl.deleteOne(dto);
        return Result.success();
    }

    @DeleteMapping("/clean")
    @Operation(summary = "清空购物车")
    public Result<?> cleanAll(){
        Long userId = BaseContext.getCurrentId();
        //删除当前用户的所有购物车记录
        shoppingCartServiceImpl.remove(Wrappers.lambdaQuery(ShoppingCart.class)
                .eq(ShoppingCart::getUserId, userId));
        return Result.success();
    }
}
