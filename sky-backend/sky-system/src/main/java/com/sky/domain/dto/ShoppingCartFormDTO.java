package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 添加购物车vo
 * @param dishFlavor 口味
 * @param dishId 菜品id
 * @param setmealId 套餐id
 */
@Schema(description = "添加购物车vo")
public record ShoppingCartFormDTO(
        @Schema(description = "口味")
        String dishFlavor,
        @Schema(description = "菜品id")
        Long dishId,
        @Schema(description = "套餐id")
        Long setmealId
) {
}
