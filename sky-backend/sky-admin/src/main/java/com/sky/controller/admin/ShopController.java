package com.sky.controller.admin;

import com.sky.constant.RedisConstant;
import com.sky.constant.ShopStatusConstant;
import com.sky.result.Result;
import com.sky.utils.RedisUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.time.Duration;

@Tag(name = "店铺状态相关接口")
@RestController
@Slf4j
@RequestMapping("/admin/shop")
public class ShopController {

    @Resource(name = "myRedisTemplate")
    private RedisTemplate<String ,Object> redisTemplate;

    @Resource
    private RedisUtil redisUtil;

    /**
     * 获取营业状态
     * @return
     */
    @GetMapping("/status")
    @Operation(summary = "获取营业状态")
    public Result<?> getShopStatus(){
        Integer status = (Integer)redisTemplate.opsForValue().get(RedisConstant.SHOP_STATUS);
        if (ObjectUtils.isEmpty(status)) {
            status = ShopStatusConstant.CLOSE;//如果redis中没有拿到默认休息中
        }
        return Result.success(null, status);
    }

    /**
     * 设置营业状态
     * @param status
     * @return
     */
    @PutMapping("/{status}")
    @Operation(summary = "设置营业状态")
    public Result<?> setShopStatus(@PathVariable Integer status){
        Duration duration = Duration.ofHours(12);
        redisUtil.setex(RedisConstant.SHOP_STATUS, status, duration.toMillis());
        return Result.success(status);
    }
}