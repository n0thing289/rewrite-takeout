package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.IgnoreFieldConstant;
import com.sky.constant.StatusConstant;
import com.sky.domain.dto.DishFormDTO;
import com.sky.domain.dto.DishPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.DishFlavor;
import com.sky.domain.vo.DishVO;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.DishFlavorMapper;
import com.sky.mapper.DishMapper;
import com.sky.service.DishService;
import com.sky.utils.AliOSSUtils;
import com.sky.validation.validator.ForeignKeyValidator;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * @author 28927
 * @description 针对表【dish(菜品)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class DishServiceImpl extends ServiceImpl<DishMapper, Dish>
        implements DishService {

    @Resource
    private AliOSSUtils aliOSSUtils;

    @Resource
    private DishMapper dishMapper;

    @Resource
    private DishFlavorMapper dishFlavorMapper;

    @Resource
    private CategoryMapper categoryMapper;

    @Resource
    private ForeignKeyValidator foreignKeyValidator;

    /**
     * 新增菜品
     *
     * @param dishFormDTO
     * @return
     */
    @Override
    public boolean save(DishFormDTO dishFormDTO) {
        //valid
        foreignKeyValidator.validCategoryId(dishFormDTO.categoryId());
        //构造好dish
        Dish dish = new Dish();
        List<DishFlavor> flavors = dishFormDTO.flavors();
        //dto的属性复制到dish中
        BeanUtils.copyProperties(dishFormDTO, dish, IgnoreFieldConstant.ID);
        //无论dto中的status有没有，默认是启用
        dish.setStatus(StatusConstant.ENABLE);
        //dish, dish_flavor添加进数据库中
        dishMapper.insert(dish);
        flavors.forEach(dishFlavor -> {
            dishFlavor.setId(null);
            dishFlavor.setDishId(dish.getId());
            dishFlavorMapper.insert(dishFlavor);
        });
        return true;
    }

    /**
     * 批量删除菜品
     *
     * @param ids
     * @return
     */
    @Override
    public boolean deleteDishByArray(List<Long> ids) {
        //oss的图片也要删除
        List<Dish> dishes = dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .select(Dish::getImage)
                .in(Dish::getId, ids));
        List<String> imgs = dishes.stream().map(dish -> dish.getImage()).collect(Collectors.toList());
        for (String img : imgs) {
            aliOSSUtils.removeByImgUrl(img);
        }
        //dish表做删除处理
        int i = dishMapper.deleteByIds(ids);
        //dish_flavor也要做删除处理: 根据菜品id去删除
        dishFlavorMapper.delete(Wrappers.lambdaQuery(DishFlavor.class)
                .in(DishFlavor::getDishId, ids));

        return true;
    }

    /**
     * 修改菜品
     *
     * @param dishFormDTO
     * @return
     */
    @Override
    public boolean updateDish(DishFormDTO dishFormDTO) {
        List<DishFlavor> flavors = dishFormDTO.flavors();
        Dish dish = new Dish();
        BeanUtils.copyProperties(dishFormDTO, dish);
        //dish表
        dishMapper.updateById(dish);
        //dishflavor
        dishFlavorMapper.delete(Wrappers.lambdaQuery(DishFlavor.class)
                .eq(DishFlavor::getDishId, dish.getId()));
        flavors.forEach(f->{
            f.setId(null);
            f.setDishId(dish.getId());
        });
        dishFlavorMapper.insert(flavors);
        return true;
    }

    /**
     * 根据id查询菜品
     *
     * @param id
     * @return
     */
    @Override
    public DishVO getById(Long id) {
        //dish
        Dish dish = dishMapper.selectById(id);
        //dish_flavor
        List<DishFlavor> flavors = dishFlavorMapper.selectList(Wrappers.lambdaQuery(DishFlavor.class)
                .eq(DishFlavor::getDishId, id));
        //category, 只查询了列名name
        Category category = categoryMapper.selectOne(Wrappers.lambdaQuery(Category.class)
                .eq(Category::getId, dish.getCategoryId())
                .select(Category::getName));
        //构造vo
        DishVO dishVO = new DishVO();
        BeanUtils.copyProperties(dish, dishVO);
        dishVO.setFlavors(flavors);
        dishVO.setCategoryId(dish.getCategoryId());
        dishVO.setCategoryName(category.getName());
        return dishVO;
    }

    /**
     * 菜品分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public List<Dish> getByPageQuery(DishPageQueryDTO dto) {
        boolean haveCategoryId = !ObjectUtils.isEmpty(dto.categoryId());
        boolean haveName = !ObjectUtils.isEmpty(dto.name());
        boolean haveStatus = !ObjectUtils.isEmpty(dto.status());

        PageHelper.startPage(dto.page(), dto.pageSize());
        Page<Dish> dishes = (Page<Dish>) dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .eq(haveCategoryId, Dish::getCategoryId, dto.categoryId())
                .like(haveName, Dish::getName, dto.name())
                .eq(haveStatus, Dish::getStatus, dto.status()));

        return dishes;
    }

    /**
     * 菜品起售停售
     *
     * @param status
     * @param id
     * @return
     */
    @Override
    public boolean updateStatus(Integer status, Long id) {
        dishMapper.update(Wrappers.lambdaUpdate(Dish.class)
                .set(Dish::getStatus, status)
                .eq(Dish::getId, id));
        return true;
    }
}




