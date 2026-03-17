package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.PageInfo;
import com.sky.domain.dto.CategoryFormDTO;
import com.sky.domain.dto.CategoryPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import com.sky.validation.groups.UpdateCategoryGroup;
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
@RequestMapping("/admin/category")
@Tag(name = "分类管理", description = "分类管理接口")
@Slf4j
public class CategoryController {
    @Resource
    private CategoryService categoryService;


    /**
     * 新增分类
     *
     * @param categoryFormDTO
     * @return
     */
    @PostMapping
    @Operation(summary = "新增分类")
    @CacheEvict(cacheNames = "userCategoryList", allEntries = true)
    public Result<?> addCategory(@RequestBody @Validated CategoryFormDTO categoryFormDTO) {
        long id = categoryService.addCategory(categoryFormDTO);
        return Result.success(id);
    }

    /**
     * 根据id删除分类
     *
     * @param id
     * @return
     */
    @DeleteMapping
    @Operation(summary = "根据id删除分类")
    @CacheEvict(cacheNames = "userCategoryList", allEntries = true)
    public Result<?> deleteById(@RequestParam Long id) {
        int i = categoryService.deleteById(id);
        return Result.success(i);
    }

    /**
     * 修改分类
     *
     * @param categoryFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "修改分类")
    @CacheEvict(cacheNames = "userCategoryList", allEntries = true)
    public Result<?> updateCategory(@RequestBody @Validated(UpdateCategoryGroup.class) CategoryFormDTO categoryFormDTO) {
        int i = categoryService.updateCategory(categoryFormDTO);
        return Result.success(i);
    }

    /**
     * 根据类型查询分类
     *
     * @param type
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "根据类型查询分类",
            parameters = @Parameter(name = "type", description = "分类类型：1为菜品分类，2为套餐分类"))
    public Result<List<Category>> getByType(@RequestParam Integer type) {
        List<Category> categories = categoryService.getBaseMapper()
                .selectList(Wrappers.lambdaQuery(Category.class)
                .eq(Category::getType, type));
        return Result.success(null, categories);
    }

    /**
     * 分类分页查询
     *
     * @param categoryPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "分类分页查询")
    public Result<BasePageQueryVO<Category>> getByPageQuery(@Validated CategoryPageQueryDTO categoryPageQueryDTO) {
        PageInfo<Category> categories = categoryService.getByPageQuery(categoryPageQueryDTO);
        BasePageQueryVO<Category> vo = new BasePageQueryVO<>(categories.getTotal(), categories.getList());
        return Result.success(null, vo);
    }


    /**
     * 启用、禁用分类
     *
     * @param status
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(summary = "启用、禁用分类", parameters = {
            @Parameter(name = "status", description = "1为启用，0为禁用"),
            @Parameter(name = "id", description = "分类id")})
    @CacheEvict(cacheNames = "userCategoryList", allEntries = true)
    public Result<?> updateStatus(@PathVariable Integer status, @RequestParam Long id) {
        Category category = new Category();
        category.setId(id);
        category.setStatus(status);
        int update = categoryService.getBaseMapper()
                .updateById(category);
        return Result.success(update);
    }
}
