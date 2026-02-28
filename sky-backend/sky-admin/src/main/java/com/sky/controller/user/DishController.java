package com.sky.controller.user;

import com.sky.domain.dto.DishPageQueryDTO;
import com.sky.domain.entity.Dish;
import com.sky.result.Result;
import com.sky.service.DishService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController("userDishController")
@RequestMapping("/user/dish")
@Tag(name = "C端-菜品浏览接口")
@Slf4j
public class DishController {

    @Resource
    private DishService dishServiceImpl;

    /**
     * 根据分类id查询菜品
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "根据分类id查询菜品")
    public Result<?> list(@RequestParam Long categoryId){
        //
        DishPageQueryDTO dto = new DishPageQueryDTO(categoryId, null, 0, 0, null);
        List<Dish> dishList = dishServiceImpl.getByPageQuery(dto);
        return Result.success(dishList);
    }
}
