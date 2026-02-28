package com.sky.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sky.domain.dto.SetmealFormDTO;
import com.sky.domain.dto.SetmealPageQueryDTO;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.SetmealVO;
import com.sky.domain.vo.UserDishVO;

import java.util.List;

/**
* @author 28927
* @description 针对表【setmeal(套餐)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface SetmealService extends IService<Setmeal> {

    /**
     * 新增套餐
     * @param setmealFormDTO
     * @return
     */
    Long addSetmeal(SetmealFormDTO setmealFormDTO);

    /**
     * 修改套餐
     * @param setmealFormDTO
     */
    boolean updateSetmeal(SetmealFormDTO setmealFormDTO);

    /**
     * 批量删除套餐
     * @param ids_long
     * @return
     */
    boolean deleteSetmealByids(List<Long> ids_long);

    /**
     * 套餐分页查询
     * @param dto
     * @return
     */
    BasePageQueryVO<Setmeal> getByPageQuery(SetmealPageQueryDTO dto);

    /**
     * 根据id获取套餐
     * @param id
     * @return
     */
    SetmealVO getById(Long id);

    /**
     * 根据套餐id查询包含的菜品
     * @param id
     * @return
     */
    List<UserDishVO> getDishesBySetmealId(Long id);
}
