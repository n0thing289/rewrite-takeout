package com.sky.service.impl;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.sky.constant.IgnoreFieldConstant;
import com.sky.constant.StatusConstant;
import com.sky.domain.dto.SetmealFormDTO;
import com.sky.domain.dto.SetmealPageQueryDTO;
import com.sky.domain.entity.Category;
import com.sky.domain.entity.Dish;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.SetmealDish;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.SetmealVO;
import com.sky.domain.vo.UserDishVO;
import com.sky.mapper.CategoryMapper;
import com.sky.mapper.DishMapper;
import com.sky.mapper.SetmealDishMapper;
import com.sky.mapper.SetmealMapper;
import com.sky.service.SetmealService;
import com.sky.utils.AliOSSUtils;
import com.sky.validation.validator.ForeignKeyValidator;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 28927
 * @description 针对表【setmeal(套餐)】的数据库操作Service实现
 * @createDate 2025-12-09 10:29:19
 */
@Service
@Transactional(rollbackFor = Exception.class)
public class SetmealServiceImpl extends ServiceImpl<SetmealMapper, Setmeal>
        implements SetmealService {

    @Resource
    private AliOSSUtils aliOSSUtils;

    @Resource
    private SetmealMapper setmealMapper;

    @Resource
    private SetmealDishMapper setmealDishMapper;

    @Resource
    private CategoryMapper categoryMapper;

    @Resource
    private ForeignKeyValidator foreignKeyValidator;

    @Resource
    private DishMapper dishMapper;

    /**
     * 新增套餐
     *
     * @param setmealFormDTO
     * @return
     */
    @Override
    public Long addSetmeal(SetmealFormDTO setmealFormDTO) {
        //valid
        foreignKeyValidator.validCategoryId(setmealFormDTO.categoryId());
        foreignKeyValidator.validSetmealDishes(setmealFormDTO.setmealDishes());
        //setmeal
        Setmeal setmeal = new Setmeal();
        BeanUtils.copyProperties(setmealFormDTO, setmeal, IgnoreFieldConstant.ID);
        setmeal.setStatus(StatusConstant.ENABLE);
        setmealMapper.insert(setmeal);
        //setmeal_dish
        List<SetmealDish> setmealDishes = setmealFormDTO.setmealDishes();
        setmealDishes.forEach(setmealDish -> {
            //建立关系
            setmealDish.setSetmealId(setmeal.getId());
            setmealDishMapper.insert(setmealDish);
        });
        return setmeal.getId();
    }

    /**
     * 修改套餐
     *
     * @param setmealFormDTO
     */
    @Override
    public boolean updateSetmeal(SetmealFormDTO setmealFormDTO) {
        Setmeal setmeal = new Setmeal();
        List<SetmealDish> setmealDishes = setmealFormDTO.setmealDishes();
        //setmeal
        foreignKeyValidator.validCategoryId(setmealFormDTO.categoryId());
        BeanUtils.copyProperties(setmealFormDTO, setmeal);
        setmealMapper.updateById(setmeal);
        //setmeal_dish
        if (ObjectUtils.isEmpty(setmealDishes)) {
            //如果为空，只删除setmealdish数据
            setmealDishMapper.delete(Wrappers.lambdaQuery(SetmealDish.class)
                    .eq(SetmealDish::getSetmealId, setmeal.getId()));
            return true;
        } else {
            //有东西就去校验和添加
            foreignKeyValidator.validSetmealDishes(setmealDishes);
            //从setmeal_dish中删除当前套餐id下的所有菜品
            setmealDishMapper.delete(Wrappers.lambdaQuery(SetmealDish.class)
                    .eq(SetmealDish::getSetmealId, setmeal.getId()));
            //然后重新去添加进去套餐含有的菜品
            setmealDishes.forEach(setmealDish -> {
                setmealDish.setSetmealId(setmeal.getId());
                setmealDishMapper.insert(setmealDish);
            });
        }
        return true;
    }

    /**
     * 批量删除套餐
     *
     * @param ids_long
     * @return
     */
    @Override
    public boolean deleteSetmealByids(List<Long> ids_long) {
        //套餐图片要删除
        List<String> imgs = setmealMapper.selectList(Wrappers.lambdaQuery(Setmeal.class)
                        .select(Setmeal::getImage)
                        .in(Setmeal::getId, ids_long))
                .stream()
                .map(Setmeal::getImage)
                .toList();
        imgs.forEach(img -> {
            aliOSSUtils.removeByImgUrl(img);
        });
        //setmeal
        setmealMapper.deleteByIds(ids_long);
        //setmeal_dish
        setmealDishMapper.delete(Wrappers.lambdaQuery(SetmealDish.class)
                .in(SetmealDish::getSetmealId, ids_long));
        return true;
    }

    /**
     * 套餐分页查询
     *
     * @param dto
     * @return
     */
    @Override
    public BasePageQueryVO<Setmeal> getByPageQuery(SetmealPageQueryDTO dto) {

        boolean haveCategoryId = !ObjectUtils.isEmpty(dto.categoryId());
        boolean haveName = !ObjectUtils.isEmpty(dto.name());
        boolean haveStatus = !ObjectUtils.isEmpty(dto.status());

        PageHelper.startPage(dto.page(), dto.pageSize());
        List<Setmeal> setmeals = setmealMapper
                .selectList(Wrappers.lambdaQuery(Setmeal.class)
                        .eq(haveCategoryId, Setmeal::getCategoryId, dto.categoryId())
                        .like(haveName, Setmeal::getName, dto.name())
                        .eq(haveStatus, Setmeal::getStatus, dto.status()));

        PageInfo<Setmeal> pageInfo = new PageInfo<>(setmeals);
        BasePageQueryVO<Setmeal> vo = new BasePageQueryVO<>();
        vo.setTotal(pageInfo.getTotal());
        vo.setRecords(pageInfo.getList());

        return vo;
    }

    /**
     * 根据id获取套餐
     *
     * @param id
     * @return
     */
    @Override
    public SetmealVO getById(Long id) {
        //setmeal
        Setmeal setmeal = setmealMapper.selectById(id);
        //setmeal_dish
        List<SetmealDish> setmealDishes = setmealDishMapper
                .selectList(Wrappers.lambdaQuery(SetmealDish.class)
                        .eq(SetmealDish::getSetmealId, id));
        //category name
        String categoryName = categoryMapper.selectOne(Wrappers.lambdaQuery(Category.class)
                .select(Category::getId, Category::getName)
                .eq(Category::getId, setmeal.getCategoryId())).getName();
        //vo
        SetmealVO vo = new SetmealVO();
        BeanUtils.copyProperties(setmeal, vo);
        vo.setSetmealDishes(setmealDishes);
        vo.setCategoryName(categoryName);
        return vo;
    }

    /**
     * c端根据套餐id查询包含的菜品
     *
     * @param id
     * @return
     */
    @Override
    public List<UserDishVO> getDishesBySetmealId(Long id) {
        /**
         * select sd.copies, d.description, d.image,d.name from setmeal_dish sd
         * left join dish d on d.id = sd.dish_id
         */
        List<SetmealDish> setmealDishList = setmealDishMapper.selectList(Wrappers.lambdaQuery(SetmealDish.class)
                .select(SetmealDish::getDishId, SetmealDish::getCopies)
                .eq(SetmealDish::getSetmealId, id));
        List<Long> dishIdList = setmealDishList.stream().map(SetmealDish::getDishId).toList();
        List<Dish> dishList = dishMapper.selectList(Wrappers.lambdaQuery(Dish.class)
                .select(Dish::getDescription, Dish::getImage, Dish::getName, Dish::getId)
                .in(Dish::getId, dishIdList));
        //处理数据-合并到成vo的列表
        List<UserDishVO> userDishVOList = new ArrayList<>();
        for (Long dishId : dishIdList) {
            UserDishVO vo = new UserDishVO();
            Integer copies = setmealDishList.stream().filter(setmealDish -> setmealDish.getDishId().equals(dishId)).toList().get(0).getCopies();
            Dish tempDish = dishList.stream().filter(dish -> dish.getId().equals(dishId)).toList().get(0);
            vo.setCopies(copies);
            vo.setDescription(tempDish.getDescription());
            vo.setImage(tempDish.getImage());
            vo.setName(tempDish.getName());
            userDishVOList.add(vo);
        }
        return userDishVOList;
    }


}




