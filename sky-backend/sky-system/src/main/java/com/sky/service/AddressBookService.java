package com.sky.service;

import com.sky.domain.dto.AddressBookFormDTO;
import com.sky.domain.entity.AddressBook;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 28927
* @description 针对表【address_book(地址簿)】的数据库操作Service
* @createDate 2025-12-09 10:29:19
*/
public interface AddressBookService extends IService<AddressBook> {

    void addOrPutAddressBook(AddressBookFormDTO dto);
}
