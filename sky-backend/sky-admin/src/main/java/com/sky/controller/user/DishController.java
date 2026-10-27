package com.sky.controller.user;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.domain.dto.DishPageQueryDTO;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.DishFlavor;
import com.sky.domain.vo.DishVO;
import com.sky.result.Result;
import com.sky.service.DishFlavorService;
import com.sky.service.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController("userDishController")
@RequestMapping("/user/dish")
@Tag(name = "C端-菜品浏览接口")
@Slf4j
public class DishController {

    @Resource
    private DishService dishServiceImpl;
    @Resource
    private DishFlavorService dishFlavorServiceImpl;
    @Resource
    private RedisTemplate<String, Object> myRedisTemplate;

    /**
     * 根据分类id查询菜品
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "根据分类id查询菜品")
    @Cacheable(value = "dishes", key = "'category:' + #categoryId + ':dish'")
    public Result<?> list(@RequestParam Long categoryId){
        //
        DishPageQueryDTO dto = new DishPageQueryDTO(categoryId, null, 0, 0, null);
        List<Dish> dishList = dishServiceImpl.getByPageQuery(dto);
        //映射成id
        List<Long> dishIds = dishList.stream().map(Dish::getId).toList();
        Map<Long, List<DishFlavor>> dishFlavorMap = dishFlavorServiceImpl.list(Wrappers.lambdaQuery(DishFlavor.class)
                        .in(DishFlavor::getDishId, dishIds))
                //根据dishId来分组，方便后续使用
                .stream()
                .collect(Collectors.groupingBy(DishFlavor::getDishId));
        //构建vo列表
        List<DishVO> dishVOS = new ArrayList<>(dishList.size());
        for (Dish dish : dishList) {
            DishVO dishVO = new DishVO();
            //复制主属性
            BeanUtils.copyProperties(dish, dishVO);
            //复制口味
            dishVO.setFlavors(dishFlavorMap.getOrDefault(dish.getId(), Collections.emptyList()));
            //添加
            dishVOS.add(dishVO);
        }
        myRedisTemplate.opsForValue().set("test", dishVOS);
        return Result.success(dishVOS);
    }
}