package com.sky.controller.admin;

import com.sky.constant.RedisConstant;
import com.sky.constant.StatusConstant;
import com.sky.exception.BaseException;
import com.sky.result.Result;
import com.sky.utils.RedisUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;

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
            throw new BaseException("店铺状态获取失败");
        }
        String statusStr  = Objects.equals(status, StatusConstant.ENABLE) ? "营业中" : "打烊了";
        log.info("获取营业状态: {}",statusStr);
        return Result.success(null, statusStr);
    }

    /**
     * 设置营业状态
     * @param status
     * @return
     */
    @PutMapping("/{status}")
    @Operation(summary = "设置营业状态")
    public Result<?> setShopStatus(@PathVariable Integer status){
        redisUtil.set(RedisConstant.SHOP_STATUS, status);
        log.info("设置营业状态为: {}", Objects.equals(status, StatusConstant.ENABLE) ? "营业中" : "打烊了");
        return Result.success();
    }
}