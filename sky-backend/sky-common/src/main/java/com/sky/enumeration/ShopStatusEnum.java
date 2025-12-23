package com.sky.enumeration;


/**
 * 店铺状态枚举（无数据库实体也适用）
 * 核心：封装状态编码+描述，提供便捷查询方法
 */
public enum ShopStatusEnum {
    /** 营业中 */
    OPEN(1, "营业中"),
    /** 歇业 */
    CLOSED_DOWN(0, "打烊");


    /** 状态编码（可自定义类型：int/String都可以） */
    private final Integer code;
    /** 状态描述（用于前端展示/日志说明） */
    private final String desc;

    // 构造器（私有，枚举的构造器必须私有）
    ShopStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 常用方法：根据编码查找枚举（业务中最常用）
     * @param code 状态编码
     * @return 对应的枚举，无匹配返回null（也可抛异常，按需调整）
     */
    public static ShopStatusEnum getByCode(Integer code) {
        if (code == null) {
            return null;
        }
        // 遍历所有枚举值，匹配编码
        for (ShopStatusEnum status : values()) {
            if (status.getCode().equals(code)) {
                return status;
            }
        }
        return null;
    }

    /**
     * 扩展方法：判断状态是否为“营业中”（按需添加）
     */
    public boolean isOpen() {
        return this == OPEN;
    }

    public Integer getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}