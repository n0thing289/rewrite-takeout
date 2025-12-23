package com.sky.service;

import com.github.pagehelper.PageInfo;
import com.sky.domain.dto.CategoryFormDTO;
import com.sky.domain.dto.CategoryPageQueryDTO;
import com.sky.domain.entity.Category;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 28927
* @description 针对表【category(菜品及套餐分类)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface CategoryService extends IService<Category> {

    /**
     * 新增分类
     * @param categoryFormDTO
     * @return
     */
    Long addCategory(CategoryFormDTO categoryFormDTO);

    /**
     * 根据id删除分类
     * @param id
     * @return
     */
    boolean deleteById(Long id);

    /**
     * 修改分类
     * @param categoryFormDTO
     * @return
     */
    boolean updateCategory(CategoryFormDTO categoryFormDTO);

    /**
     * 分类分页查询
     * @param categoryPageQueryDTO
     * @return
     */
    PageInfo<Category> getByPageQuery(CategoryPageQueryDTO categoryPageQueryDTO);
}
