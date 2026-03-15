package com.sky.domain.vo;

import com.sky.domain.entity.DishFlavor;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "根据id查询菜品vo")
@Data //@Data注解可以自动生成Getter、Setter、equals、hashCode和toString方法，相当于同时使用了@Getter、@Setter、@EqualsAndHashCode和@ToString注解。
@AllArgsConstructor
@NoArgsConstructor
public class DishVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "菜品id")
    private Long id;

    @Schema(description = "菜品图片路径")
    private String image;

    @Schema(description = "菜品名称")
    private String name;

    @Schema(description = "菜品价格")
    private BigDecimal price;

    @Schema(description = "菜品状态：1为起售，0为停售")
    private Integer status;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "分类id")
    private Long categoryId;

    @Schema(description = "分类名称")
    private String categoryName;

    @Schema(description = "菜品描述")
    private String description;

    @Schema(description = "口味")
    private List<DishFlavor> flavors;
}
