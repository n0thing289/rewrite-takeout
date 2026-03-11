package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "c端历史订单查询dto")
public record HistoryOrdersPageQueryDTO(
        Integer page,
        Integer pageSize,
        Integer status
) {
}
