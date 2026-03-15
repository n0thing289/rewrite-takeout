package com.sky.controller.admin;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.domain.dto.SetmealFormDTO;
import com.sky.domain.dto.SetmealPageQueryDTO;
import com.sky.domain.entity.Setmeal;
import com.sky.domain.vo.BasePageQueryVO;
import com.sky.domain.vo.SetmealVO;
import com.sky.result.Result;
import com.sky.service.SetmealService;
import com.sky.utils.MyArrayUtils;
import com.sky.validation.groups.AddSetmealGroup;
import com.sky.validation.groups.UpdateSetmealGroup;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/setmeal")
@Tag(name = "套餐管理", description = "套餐管理接口")
@Slf4j
public class SetmealController {

    @Resource
    private SetmealService setmealService;

    /**
     * 新增套餐
     *
     * @param setmealFormDTO
     * @return
     */
    @PostMapping
    @Operation(summary = "新增套餐")
    @CacheEvict(cacheNames = "setmeals", key = "'category:'+#setmealFormDTO.categoryId()+':setmeal'")
    public Result<?> addSetmeal(@RequestBody @Validated(AddSetmealGroup.class) SetmealFormDTO setmealFormDTO) {
        setmealService.addSetmeal(setmealFormDTO);
        return Result.success();
    }

    /**
     * 修改套餐
     *
     * @param setmealFormDTO
     * @return
     */
    @PutMapping
    @Operation(summary = "修改套餐")
    @CacheEvict(cacheNames = "setmeals", allEntries = true)
    public Result<?> updateSetmeal(@RequestBody @Validated(UpdateSetmealGroup.class) SetmealFormDTO setmealFormDTO) {
        setmealService.updateSetmeal(setmealFormDTO);
        return Result.success();
    }

    /**
     * 批量删除套餐
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    @Operation(summary = "批量删除套餐")
    @CacheEvict(cacheNames = "setmeals", allEntries = true)
    public Result<?> deleteSetmealByids(@RequestParam String ids) {
        List<Long> ids_long = MyArrayUtils.strArrToLongList(ids, MyArrayUtils.SEQ);
        setmealService.deleteSetmealByids(ids_long);
        return Result.success();
    }

    /**
     * 根据id查询套餐
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询套餐")
    public Result<SetmealVO> getById(@PathVariable Long id) {
        SetmealVO vo = setmealService.getById(id);
        //return
        return Result.success(null, vo);
    }

    /**
     * 套餐分页查询
     *
     * @param dto
     * @return
     */
    @GetMapping("/page")
    @Operation(summary = "套餐分页查询")
    public Result<BasePageQueryVO<Setmeal>> getByPageQuery(@Validated SetmealPageQueryDTO dto) {
        BasePageQueryVO<Setmeal> vo = setmealService.getByPageQuery(dto);
        return Result.success(null, vo);
    }

    /**
     * 套餐起售、停售
     *
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @Operation(summary = "套餐起售、停售")
    @CacheEvict(cacheNames = "setmeals", allEntries = true)
    public Result<?> updateStatus(
            @PathVariable Integer status,
            @RequestParam Long id
    ) {
        //根据id修改status
        boolean i = setmealService.update(Wrappers.lambdaUpdate(Setmeal.class)
                .set(Setmeal::getStatus, status)
                .eq(Setmeal::getId, id));
        return Result.success(i);
    }
}
