package com.sky.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.sky.context.BaseContext;
import com.sky.domain.dto.AddressBookFormDTO;
import com.sky.domain.entity.AddressBook;
import com.sky.service.AddressBookService;
import com.sky.mapper.AddressBookMapper;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

/**
* @author 28927
* @description 针对表【address_book(地址簿)】的数据库操作Service实现
* @createDate 2025-12-09 10:29:19
*/
@Service
public class AddressBookServiceImpl extends ServiceImpl<AddressBookMapper, AddressBook>
    implements AddressBookService{

    @Resource
    private AddressBookMapper addressBookMapper;

    @Override
    public void addOrPutAddressBook(AddressBookFormDTO dto) {
        AddressBook addressBook = new AddressBook();
        BeanUtils.copyProperties(dto, addressBook);
        addressBook.setIsDefault(0);
        addressBook.setUserId(BaseContext.getCurrentId());
        addressBookMapper.insertOrUpdate(addressBook);
    }
}




