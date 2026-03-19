package com.sky.controller.user;

import com.sky.constant.RedisConstant;
import com.sky.constant.ShopStatusConstant;
import com.sky.result.Result;
import com.sky.utils.RedisUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("userShopController")
@RequestMapping("/user/shop")
@Slf4j
@Tag(name = "C端-店铺操作接口")
public class ShopController {

    @Resource
    private RedisUtil redisUtil;

    /**
     * 获取营业状态
     * @return
     */
    @GetMapping("/status")
    @Operation(summary = "c端获取营业状态")
    public Result<?> status(){
        Integer status = (Integer) redisUtil.get(RedisConstant.SHOP_STATUS);
        if (ObjectUtils.isEmpty(status)){
            status = ShopStatusConstant.CLOSE;
        }
        return Result.success(status);
    }

    @GetMapping("/getMerchantInfo")
    @Operation(summary = "")
    public Result<?> getMerchantInfo(){
        return Result.success("TODO");
    }
}
