package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.Page;
import com.sky.domain.dto.DishFormDTO;
import com.sky.domain.dto.DishPageQueryDTO;
import com.sky.domain.entity.Dish;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.DishVO;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.utils.MyArrayUtils;
import com.sky.validation.groups.UpdateDishGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/dish")
@Tag(name = "菜品管理", description = "菜品管理接口")
@Slf4j
public class DishController {
    @Resource
    private DishService dishService;

    /**
     * 新增菜品
     *
     * @return
     */
    @PostMapping
    @Operation(summary = "新增菜品")
    @CacheEvict(cacheNames = "dishes", key = "'category:'+ #dishFormDTO.categoryId() + ':dish'")
    public Result<?> addDish(@RequestBody @Validated DishFormDTO dishFormDTO) {
        dishService.save(dishFormDTO);
        return Result.success();
    }

    /**
     * 批量删除菜品
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    @Operation(summary = "批量删除菜品", parameters = @Parameter(name = "ids", description = "多个id用,分割"))
    @CacheEvict(cacheNames = "dishes", allEntries = true)
    public Result<?> deleteDishByArray(@RequestParam String ids) {
        dishService.deleteDishByArray(MyArrayUtils.strArrToLongList(ids, ","));
        return Result.success();
    }

    /**
     * 修改菜品
     *
     * @return
     */
    @PutMapping
    @Operation(summary = "修改菜品")
    @CacheEvict(cacheNames = "dishes", allEntries = true)
    public Result<?> updateDish(@RequestBody @Validated(UpdateDishGroup.class) DishFormDTO dishFormDTO) {
        dishService.updateDish(dishFormDTO);
        return Result.success();
    }

    /**
     * 根据id查询菜品
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询菜品", parameters = @Parameter(name = "id", description = "菜品id"))
    public Result<DishVO> getById(@PathVariable Long id) {
        DishVO dishVO = dishService.getById(id);
        return Result.success(null, dishVO);
    }

    /**
     * 根据分类id查询菜品
     *
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "根据分类id查询菜品", parameters = @Parameter(name = "categoryId", description = "分类id"))
    public Result<List<Dish>> getByCategoryId(@RequestParam Long categoryId) {
        List<Dish> dishes = dishService.getBaseMapper().selectList(Wrappers.lambdaQuery(Dish.class)
                .eq(Dish::getCategoryId, categoryId));
        return Result.success(null, dishes);
    }

    /**
     * 菜品分页查询
     *
     * @param dto
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "菜品分页查询")
    public Result<BasePageQueryVO<Dish>> getByPageQuery(@Validated DishPageQueryDTO dto) {
        Page<Dish> dishs = (Page<Dish>) dishService.getByPageQuery(dto);
        BasePageQueryVO<Dish> vo = new BasePageQueryVO<>(dishs.getTotal(), dishs);
        return Result.success(null, vo);
    }

    /**
     * 菜品起售停售
     *
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(summary = "菜品起售停售", parameters = {
            @Parameter(name = "status", description = "状态"),
            @Parameter(name = "id", description = "菜品id")})
    @CacheEvict(cacheNames = "dishes", allEntries = true)
    public Result<?> updateStatus(@PathVariable Integer status, @RequestParam Long id) {
        dishService.updateStatus(status, id);
        return Result.success();
    }
}
