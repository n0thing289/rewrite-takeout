package com.sky.controller.user;

import com.github.pagehelper.PageInfo;
import com.sky.domain.dto.CategoryPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController("userCategoryController")
@RequestMapping("/user/category")
@Slf4j
@Tag(name = "C端-分类接口")
public class CategoryController {

    @Resource
    private CategoryService categoryServiceImpl;

    @Operation(description = "条件查询")
    @GetMapping("/list")
    public Result<?> list(CategoryPageQueryDTO dto){
        log.info("c端-条件查询: {}",dto);
        dto = new CategoryPageQueryDTO(null, dto.type(), 0, 0);
        PageInfo<Category> byPageQuery = categoryServiceImpl.getByPageQuery(dto);
        System.out.println(byPageQuery.getList());
        return Result.success(byPageQuery.getList());
    }

}
