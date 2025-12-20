package com.sky.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sky.constant.StatusConstant;
import com.sky.domain.dto.CategoryFormDTO;
import com.sky.domain.entity.Category;
import com.sky.mapper.CategoryMapper;
import com.sky.service.CategoryService;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
* @author 28927
* @description 针对表【category(菜品及套餐分类)】的数据库操作Service实现
* @createDate 2025-12-09 10:29:19
*/
@Service
@Transactional
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService{

    @Resource
    private CategoryMapper categoryMapper;

    /**
     * 新增分类
     *
     * @param categoryFormDTO
     * @return
     */
    @Override
    public Long addCategory(CategoryFormDTO categoryFormDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryFormDTO, category);
        category.setStatus(StatusConstant.ENABLE);
        categoryMapper.insert(category);
        return category.getId();
    }

    /**
     * 根据id删除分类
     *
     * @param id
     * @return
     */
    @Override
    public boolean deleteById(Long id) {
        categoryMapper.deleteById(id);
        return true;
    }

    /**
     * 修改分类
     *
     * @param categoryFormDTO
     * @return
     */
    @Override
    public boolean updateCategory(CategoryFormDTO categoryFormDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryFormDTO, category);
        categoryMapper.updateById(category);
        return true;
    }
}




