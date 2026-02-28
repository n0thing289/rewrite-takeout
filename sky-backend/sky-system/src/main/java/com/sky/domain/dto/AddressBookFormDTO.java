package com.sky.domain.dto;

import com.sky.validation.groups.UpdateAddressGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Schema(description = "地址簿表单dto")
public record AddressBookFormDTO(
        String cityCode,
        String cityName,
        String consignee,
        @NotBlank(message = "详细地址不能为空")
        String detail,
        String districtCode,
        String districtName,
        @NotNull(message = "修改地址时id不能缺少!",groups = UpdateAddressGroup.class)
        Long id,
        Integer isDefault,
        String label,
        @NotBlank(message = "手机号不能为空")
        String phone,
        String provinceCode,
        String provinceName,
        @NotBlank(message = "性别不能为空")
        String sex,
        Long userId
) {
}
