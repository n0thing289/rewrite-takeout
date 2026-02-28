package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "设置默认地址时用的dto")
public record DefaultAddressDTO(
        Long id
) {
}
