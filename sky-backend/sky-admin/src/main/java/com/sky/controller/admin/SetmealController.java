package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.github.pagehelper.PageInfo;
import com.sky.domain.dto.SetmealFormDTO;
import com.sky.domain.dto.SetmealPageQueryDTO;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.entity.SetmealDish;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.SetmealVO;
import com.sky.result.ApiResult;
import com.sky.service.SetmealDishService;
import com.sky.service.SetmealService;
import com.sky.utils.MyArrayUtils;
import com.sky.validation.groups.AddSetmealGroup;
import com.sky.validation.groups.UpdateSetmealGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/setmeal")
@Tag(name = "套餐管理", description = "套餐管理接口")
public class SetmealController {

    @Resource
    private SetmealService setmealService;

    @Resource
    private SetmealDishService setmealDishService;

    /**
     * 新增套餐
     *
     * @param setmealFormDTO
     * @return
     */
    @PostMapping
    @Operation(summary = "新增套餐")
    public ApiResult<?> addSetmeal(@RequestBody @Validated(AddSetmealGroup.class) SetmealFormDTO setmealFormDTO) {
        setmealService.addSetmeal(setmealFormDTO);
        return ApiResult.success();
    }

    /**
     * 修改套餐
     *
     * @param setmealFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "修改套餐")
    public ApiResult<?> updateSetmeal(@RequestBody @Validated(UpdateSetmealGroup.class) SetmealFormDTO setmealFormDTO) {
        setmealService.updateSetmeal(setmealFormDTO);
        return ApiResult.success();
    }

    /**
     * 批量删除套餐
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    @Operation(summary = "批量删除套餐")
    public ApiResult<?> deleteSetmealByids(@RequestParam String ids) {
        List<Long> ids_long = MyArrayUtils.strArrToLongList(ids, MyArrayUtils.SEQ);
        setmealService.deleteSetmealByids(ids_long);
        return ApiResult.success();
    }

    /**
     * 根据id查询套餐
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询套餐")
    public ApiResult<SetmealVO> getById(@PathVariable Long id) {
        //setmeal
        Setmeal setmeal = setmealService.getById(id);
        //setmeal_dish
        List<SetmealDish> setmealDishes = setmealDishService.getBaseMapper()
                .selectList(Wrappers.lambdaQuery(SetmealDish.class)
                        .eq(SetmealDish::getSetmealId, id));
        //vo
        SetmealVO vo = new SetmealVO();
        BeanUtils.copyProperties(setmeal, vo);
        vo.setSetmealDishes(setmealDishes);
        return ApiResult.success(null, vo);
    }

    /**
     * 套餐分页查询
     * @param dto
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "套餐分页查询")
    public ApiResult<BasePageQueryVO<Setmeal>> getByPageQuery(@RequestParam SetmealPageQueryDTO dto) {

        PageInfo<Setmeal> pageInfo = setmealService.getByPageQuery(dto);

        BasePageQueryVO<Setmeal> vo = new BasePageQueryVO<>();
        vo.setTotal(pageInfo.getTotal());
        vo.setRecords(pageInfo.getList());

        return ApiResult.success(null, vo);
    }
}
