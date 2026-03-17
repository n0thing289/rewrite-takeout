package com.sky.domain.vo;

import com.sky.domain.entity.DishFlavor;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 根据id查询菜品vo
 */
@Schema(description = "根据id查询菜品vo")
@Data //@Data注解可以自动生成Getter、Setter、equals、hashCode和toString方法，相当于同时使用了@Getter、@Setter、@EqualsAndHashCode和@ToString注解。
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DishVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 菜品id
     */
    @Schema(description = "菜品id")
    private Long id;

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

    /**
     * 菜品价格
     */
    @Schema(description = "菜品价格")
    private BigDecimal price;

    /**
     * 菜品状态：1为起售，0为停售
     */
    @Schema(description = "菜品状态：1为起售，0为停售")
    private Integer status;

    /**
     * 修改时间
     */
    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    /**
     * 分类id
     */
    @Schema(description = "分类id")
    private Long categoryId;

    /**
     * 分类名称
     */
    @Schema(description = "分类名称")
    private String categoryName;

    /**
     * 菜品描述
     */
    @Schema(description = "菜品描述")
    private String description;

    /**
     * 口味
     */
    @Schema(description = "口味")
    private List<DishFlavor> flavors;
}
