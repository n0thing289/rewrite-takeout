package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 根据套餐id查询包含的菜品vo
 *
 * @author 28927
 * @date 2026/03/17
 */
@Schema(description = "根据套餐id查询包含的菜品vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDishVO implements Serializable {
    /**
     * 份数
     */
    @Schema(description = "份数")
    private Integer copies;
    /**
     * 菜品描述
     */
    @Schema(description = "菜品描述")
    private String description;
    /**
     * 菜品图片路径
     */
    @Schema(description = "菜品图片路径")
    private String image;
    /**
     * 菜品名称
     */
    @Schema(description = "菜品名称")
    private String name;


    @Serial
    private static final long serialVersionUID = 1L;
}
