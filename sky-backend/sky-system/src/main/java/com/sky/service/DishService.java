package com.sky.service;

import com.sky.domain.dto.DishFormDTO;
import com.sky.domain.dto.DishPageQueryDTO;
import com.sky.domain.entity.Dish;
import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.domain.vo.DishVO;

import java.util.List;

/**
* @author 28927
* @description 针对表【dish(菜品)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface DishService extends IService<Dish> {

    /**
     * 新增菜品
     * @param dishFormDTO
     * @return
     */
    boolean save(DishFormDTO dishFormDTO);

    /**
     * 批量删除菜品
     * @param ids
     * @return
     */
    boolean deleteDishByArray(List<Long> ids);

    /**
     * 修改菜品
     * @param dishFormDTO
     * @return
     */
    boolean updateDish(DishFormDTO dishFormDTO);

    /**
     * 根据id查询菜品
     * @param id
     * @return
     */
    DishVO getById(Long id);

    /**
     * 菜品分页查询
     * @param dto
     * @return
     */
    List<Dish> getByPageQuery(DishPageQueryDTO dto);

    /**
     * 菜品起售停售
     * @param status
     * @param id
     * @return
     */
    boolean updateStatus(Integer status, Long id);
}
