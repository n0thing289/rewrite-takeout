package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.IgnoreFieldConstant;
import com.sky.constant.MessageConstant;
import com.sky.constant.StatusConstant;
import com.sky.domain.dto.CategoryFormDTO;
import com.sky.domain.dto.CategoryPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Setmeal;
import com.sky.exception.BaseException;
import com.sky.service.CategoryService;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
* @author 28927
* @description 针对表【category(菜品及套餐分类)】的数据库操作Service实现
* @createDate 2025-12-09 10:29:19
*/
@Service
@Transactional
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category>
    implements CategoryService {

    @Resource
    private CategoryMapper categoryMapper;

    @Resource
    private DishMapper dishMapper;

    @Resource
    private SetmealMapper setmealMapper;


    /**
     * 新增分类
     *
     * @param categoryFormDTO
     * @return
     */
    @Override
    public Long addCategory(CategoryFormDTO categoryFormDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryFormDTO, category, IgnoreFieldConstant.ID);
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
    public int deleteById(Long id) {
        //dish表中含有category字段，删除前要先检查
        Long dishWithCurrentCategoryIdCount = dishMapper.selectCount(Wrappers.lambdaQuery(Dish.class)
                .eq(Dish::getCategoryId, id));
        if(dishWithCurrentCategoryIdCount > 0L){
            throw new BaseException(MessageConstant.CATEGORY_BE_RELATED_BY_DISH);
        }
        //setmeal表中含有category字段，删除前要先检查关联性
        Long setmealWithCurrentCategoryIdCount = setmealMapper.selectCount(Wrappers.lambdaQuery(Setmeal.class)
                .eq(Setmeal::getCategoryId, id));
        if(setmealWithCurrentCategoryIdCount > 0L){
            throw new BaseException(MessageConstant.CATEGORY_BE_RELATED_BY_SETMEAL);
        }
        //删除
        return categoryMapper.deleteById(id);
    }

    /**
     * 修改分类
     *
     * @param categoryFormDTO
     * @return
     */
    @Override
    public int updateCategory(CategoryFormDTO categoryFormDTO) {
        Category category = new Category();
        BeanUtils.copyProperties(categoryFormDTO, category);
        return categoryMapper.updateById(category);
    }

    /**
     * 分类分页查询
     *
     * @param categoryPageQueryDTO
     * @return
     */
    @Override
    public PageInfo<Category> getByPageQuery(CategoryPageQueryDTO categoryPageQueryDTO) {
        //
        Integer page = categoryPageQueryDTO.page();
        Integer pageSize = categoryPageQueryDTO.pageSize();
        String name = categoryPageQueryDTO.name();
        Integer type = categoryPageQueryDTO.type();
        //
        PageHelper.startPage(page, pageSize);
        List<Category> categories = categoryMapper.selectList(Wrappers.lambdaQuery(Category.class)
                .like(name!=null, Category::getName, name)
                .eq(type!=null, Category::getType, type)
                .orderByAsc(Category::getSort));
        return new PageInfo<>(categories);
    }
}




