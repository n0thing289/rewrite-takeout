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
import java.math.BigDecimal;

/**
 * 套餐菜品关系
 *
 * @TableName setmeal_dish
 */
@TableName(value = "setmeal_dish")
@SchemaProperties({
        @SchemaProperty(name = "id", schema = @Schema(description = "套餐和菜品关系id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)),
        @SchemaProperty(name = "name", schema = @Schema(description = "菜品名称", requiredMode = Schema.RequiredMode.REQUIRED)),
        @SchemaProperty(name = "price", schema = @Schema(description = "菜品价格", requiredMode = Schema.RequiredMode.REQUIRED)),
        @SchemaProperty(name = "setmealId", schema = @Schema(description = "套餐id", requiredMode = Schema.RequiredMode.REQUIRED)),
        @SchemaProperty(name = "copies", schema = @Schema(description = "份数", requiredMode = Schema.RequiredMode.REQUIRED)),
        @SchemaProperty(name = "dishId", schema = @Schema(description = "菜品id", requiredMode = Schema.RequiredMode.REQUIRED))
})
public class SetmealDish implements Serializable {
    /**
     * 主键
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 套餐id
     */
    private Long setmealId;

    /**
     * 菜品id
     */
    private Long dishId;

    /**
     * 菜品名称 （冗余字段）
     */
    private String name;

    /**
     * 菜品单价（冗余字段）
     */
    private BigDecimal price;

    /**
     * 菜品份数
     */
    private Integer copies;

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
     * 套餐id
     */
    public Long getSetmealId() {
        return setmealId;
    }

    /**
     * 套餐id
     */
    public void setSetmealId(Long setmealId) {
        this.setmealId = setmealId;
    }

    /**
     * 菜品id
     */
    public Long getDishId() {
        return dishId;
    }

    /**
     * 菜品id
     */
    public void setDishId(Long dishId) {
        this.dishId = dishId;
    }

    /**
     * 菜品名称 （冗余字段）
     */
    public String getName() {
        return name;
    }

    /**
     * 菜品名称 （冗余字段）
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 菜品单价（冗余字段）
     */
    public BigDecimal getPrice() {
        return price;
    }

    /**
     * 菜品单价（冗余字段）
     */
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    /**
     * 菜品份数
     */
    public Integer getCopies() {
        return copies;
    }

    /**
     * 菜品份数
     */
    public void setCopies(Integer copies) {
        this.copies = copies;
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
        SetmealDish other = (SetmealDish) that;
        return (this.getId() == null ? other.getId() == null : this.getId().equals(other.getId()))
                && (this.getSetmealId() == null ? other.getSetmealId() == null : this.getSetmealId().equals(other.getSetmealId()))
                && (this.getDishId() == null ? other.getDishId() == null : this.getDishId().equals(other.getDishId()))
                && (this.getName() == null ? other.getName() == null : this.getName().equals(other.getName()))
                && (this.getPrice() == null ? other.getPrice() == null : this.getPrice().equals(other.getPrice()))
                && (this.getCopies() == null ? other.getCopies() == null : this.getCopies().equals(other.getCopies()));
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((getId() == null) ? 0 : getId().hashCode());
        result = prime * result + ((getSetmealId() == null) ? 0 : getSetmealId().hashCode());
        result = prime * result + ((getDishId() == null) ? 0 : getDishId().hashCode());
        result = prime * result + ((getName() == null) ? 0 : getName().hashCode());
        result = prime * result + ((getPrice() == null) ? 0 : getPrice().hashCode());
        result = prime * result + ((getCopies() == null) ? 0 : getCopies().hashCode());
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append(" [");
        sb.append("Hash = ").append(hashCode());
        sb.append(", id=").append(id);
        sb.append(", setmealId=").append(setmealId);
        sb.append(", dishId=").append(dishId);
        sb.append(", name=").append(name);
        sb.append(", price=").append(price);
        sb.append(", copies=").append(copies);
        sb.append(", serialVersionUID=").append(serialVersionUID);
        sb.append("]");
        return sb.toString();
    }
}