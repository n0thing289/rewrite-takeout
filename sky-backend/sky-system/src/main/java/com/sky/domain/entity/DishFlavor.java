package com.sky.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.SchemaProperties;
import io.swagger.v3.oas.annotations.media.SchemaProperty;

import java.io.Serial;
import java.io.Serializable;

/**
 * 菜品口味关系表
 *
 * @TableName dish_flavor
 */
@TableName(value = "dish_flavor")
@SchemaProperties({
        @SchemaProperty(name = "id", schema = @Schema(description = "口味id")),
        @SchemaProperty(name = "dishId", schema = @Schema(description = "菜品id")),
        @SchemaProperty(name = "name", schema = @Schema(description = "口味名称")),
        @SchemaProperty(name = "value", schema = @Schema(description = "口味值"))
})
public class DishFlavor implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 菜品
     */

    private Long dishId;

    /**
     * 口味名称
     */

    private String name;

    /**
     * 口味数据list
     */
    private String value;

    @TableField(exist = false)
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    public Long getId() {
        return id;
    }

    /**
     * 主键
     */
    public void setId(Long id) {
        this.id = id;
    }

    /**
     * 菜品
     */
    public Long getDishId() {
        return dishId;
    }

    /**
     * 菜品
     */
    public void setDishId(Long dishId) {
        this.dishId = dishId;
    }

    /**
     * 口味名称
     */
    public String getName() {
        return name;
    }

    /**
     * 口味名称
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 口味数据list
     */
    public String getValue() {
        return value;
    }

    /**
     * 口味数据list
     */
    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public boolean equals(Object that) {
        if (this == that) {
            return true;
        }
        if (that == null) {
            return false;
        }
        if (getClass() != that.getClass()) {
            return false;
        }
        DishFlavor other = (DishFlavor) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getDishId() == null ? other.getDishId() == null : this.getDishId().equals(other.getDishId()))
                && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
                && (this.getValue() == null ? other.getValue() == null : this.getValue().equals(other.getValue()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getDishId() == null) ? 0 : getDishId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getValue() == null) ? 0 : getValue().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", dishId=").append(dishId);
        sb.append(", name=").append(name);
        sb.append(", value=").append(value);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}