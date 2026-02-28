package com.sky.controller.user;

import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.sky.context.BaseContext;
import com.sky.domain.dto.AddressBookFormDTO;
import com.sky.domain.dto.DefaultAddressDTO;
import com.sky.domain.entity.AddressBook;
import com.sky.result.Result;
import com.sky.service.AddressBookService;
import com.sky.validation.groups.UpdateAddressGroup;
import io.swagger.v3.oas.annotations.Operation;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("userAddressController")
@RequestMapping("/user/addressBook")
@Tag(name = "C端-地址簿接口")
@Slf4j
public class AddressController {

    @Resource
    private AddressBookService addressBookServiceImpl;

    /**
     * 新增地址接口
     *
     * @param dto
     * @return
     */
    @PostMapping
    @Operation(summary = "新增地址")
    public Result<?> addAddressBook(@RequestBody AddressBookFormDTO dto) {
        log.info("新增地址: {}", dto);
        addressBookServiceImpl.addOrPutAddressBook(dto);
        return Result.success();
    }

    /**
     * 查询当前登录用户的所有地址信息
     *
     * @return
     */
    @GetMapping("/list")
    @Operation(summary = "查询当前登录用户的所有地址信息")
    public Result<?> getAllAddressByCurrUser() {
        log.info("查询当前登录用户的所有地址信息: current user={}", BaseContext.getCurrentId());
        List<AddressBook> addressBookList = addressBookServiceImpl.list(Wrappers.lambdaQuery(AddressBook.class)
                .eq(AddressBook::getUserId, BaseContext.getCurrentId()));
        return Result.success(addressBookList);
    }

    /**
     * 查询默认地址
     *
     * @return
     */
    @GetMapping("/default")
    @Operation(description = "查询默认地址")
    public Result<?> getDefaultAddress() {
        log.info("查询默认地址: current user={}", BaseContext.getCurrentId());
        AddressBook defaultAddressBook = addressBookServiceImpl.getOne(Wrappers.lambdaQuery(AddressBook.class)
                .eq(AddressBook::getUserId, BaseContext.getCurrentId())
                .eq(AddressBook::getIsDefault, 1));//默认地址
        return Result.success(defaultAddressBook);
    }

    /**
     * 根据id修改地址
     *
     * @param dto
     * @return
     */
    @PutMapping
    @Operation(summary = "根据id修改地址")
    public Result<?> updateAddress(@RequestBody @Validated(UpdateAddressGroup.class) AddressBookFormDTO dto) {
        log.info("根据id修改地址: {}", dto);
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(dto, addressBook);
        addressBook.setUserId(BaseContext.getCurrentId());
        addressBookServiceImpl.updateById(addressBook);
        return Result.success();
    }

    /**
     * 根据id删除地址
     *
     * @param id
     * @return
     */
    @DeleteMapping
    @Operation(summary = "根据id删除地址")
    public Result<?> deleteAddress(@RequestParam Long id) {
        log.info("根据id删除地址: id={}", id);
        addressBookServiceImpl.removeById(id);
        return Result.success();
    }

    /**
     * 根据id查询地址
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @Operation(summary = "根据id查询地址")
    public Result<?> getAddressById(@PathVariable Long id) {
        log.info("根据id查询地址: id={}", id);
        AddressBook addressBook = addressBookServiceImpl.getById(id);
        return Result.success(addressBook);
    }

    /**
     * 设置默认地址
     *
     * @param dto
     * @return
     */
    @PutMapping("/default")
    @Operation(summary = "设置默认地址")
    public Result<?> setDefaultAddress(@RequestBody DefaultAddressDTO dto) {
        log.info("设置默认地址: id={}", dto.id());
        addressBookServiceImpl.update(Wrappers.lambdaUpdate(AddressBook.class)
                .set(AddressBook::getIsDefault,0)
                .eq(AddressBook::getUserId, BaseContext.getCurrentId()));
        addressBookServiceImpl.update(Wrappers.lambdaUpdate(AddressBook.class)
                .set(AddressBook::getIsDefault, 1)
                .eq(AddressBook::getId, dto.id())
                .eq(AddressBook::getUserId, BaseContext.getCurrentId()));
        return Result.success();
    }
}
