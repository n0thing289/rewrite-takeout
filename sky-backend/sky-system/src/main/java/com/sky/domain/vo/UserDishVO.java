package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 根据套餐id查询包含的菜品vo
 */
@Schema(description = "根据套餐id查询包含的菜品vo")
@Data
public class UserDishVO implements Serializable {
    private Integer copies;
    private String description;
    private String image;
    private String name;

    @Serial
    private static final long serialVersionUID = 1L;
}
