package com.sky.controller.user;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.vo.UserDishVO;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("userSetmealController")
@RequestMapping("/user/setmeal")
@Tag(name = "C端-套餐浏览接口")
@Slf4j
public class SetmealController {

    @Resource
    private SetmealService setmealServiceImpl;


    /**
     * 根据分类id查询套餐
     *
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "根据分类id查询套餐")
    @Cacheable(cacheNames = "setmeals", key = "'category:'+#categoryId+':setmeal'")
    public Result<?> list(@RequestParam Long categoryId) {
        log.info("根据分类id查询套餐: categoryId={}", categoryId);
        List<Setmeal> setmealList = setmealServiceImpl.list(Wrappers.lambdaQuery(Setmeal.class)
                .eq(Setmeal::getCategoryId, categoryId));
        return Result.success(setmealList);
    }

    /**
     * 根据套餐id查询包含的菜品
     *
     * @param id
     * @return
     */
    @GetMapping("/dish/{id}")
    @Operation(summary = "根据套餐id查询包含的菜品")
    @Cacheable(cacheNames = "dishes", key = "'setmeal:'+#id+':dish'")
    public Result<?> getDishesBySetmealId(@PathVariable Long id) {
        log.info("根据套餐id查询包含的菜品: id={}", id);
        List<UserDishVO> dishList = setmealServiceImpl.getDishesBySetmealId(id);
        return Result.success(dishList);
    }
}
