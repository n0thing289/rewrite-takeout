package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.domain.dto.CategoryFormDTO;
import com.sky.domain.dto.CategoryPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.result.ApiResult;
import com.sky.service.CategoryService;
import com.sky.validation.groups.UpdateCategoryGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/category")
@Tag(name = "分类管理", description = "分类管理接口")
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
    public ApiResult<?> addCategory(@RequestBody @Validated CategoryFormDTO categoryFormDTO) {
        long id = categoryService.addCategory(categoryFormDTO);
        return ApiResult.success();
    }

    /**
     * 根据id删除分类
     *
     * @param id
     * @return
     */
    @DeleteMapping
    @Operation(summary = "根据id删除分类")
    public ApiResult<?> deleteById(@RequestParam Long id) {
        categoryService.deleteById(id);
        return ApiResult.success();
    }

    /**
     * 修改分类
     *
     * @param categoryFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "修改分类")
    public ApiResult<?> updateCategory(@RequestBody @Validated(UpdateCategoryGroup.class) CategoryFormDTO categoryFormDTO) {
        categoryService.updateCategory(categoryFormDTO);
        return ApiResult.success();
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
    public ApiResult<List<Category>> getByType(@RequestParam Integer type) {
        List<Category> categories = categoryService.getBaseMapper()
                .selectList(Wrappers.lambdaQuery(Category.class)
                .eq(Category::getType, type));
        return ApiResult.success(null, categories);
    }

    /**
     * 分类分页查询
     *
     * @param categoryPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "分类分页查询")
    public ApiResult<BasePageQueryVO<Category>> getByPageQuery(@RequestParam @Validated CategoryPageQueryDTO categoryPageQueryDTO) {
        PageHelper.startPage(categoryPageQueryDTO.page(), categoryPageQueryDTO.pageSize());
        Page<Category> categories = (Page<Category>) categoryService.getBaseMapper()
                .selectList(Wrappers.lambdaQuery(Category.class)
                .eq(Category::getName, categoryPageQueryDTO.name())
                .eq(Category::getType, categoryPageQueryDTO.type()));
        BasePageQueryVO<Category> vo = new BasePageQueryVO<>(categories.getTotal(), categories);
        return ApiResult.success(null, vo);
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
    public ApiResult<?> updateStatus(@PathVariable Integer status, @RequestParam Long id) {
        categoryService.getBaseMapper().update(Wrappers.lambdaUpdate(Category.class)
                .set(Category::getStatus, status)
                .eq(Category::getId, id));
        return ApiResult.success();
    }
}
