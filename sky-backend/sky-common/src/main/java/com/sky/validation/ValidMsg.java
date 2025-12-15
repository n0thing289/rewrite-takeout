package com.sky.validation;

public class ValidMsg {
    public static final String NOT_BlANK = "不能为空串";
    public static final String NOT_NULL = "不能为空";

    public static String notBlank(String field){
        return field + NOT_BlANK;
    }

    public static String notNull(String field){
        return field + NOT_NULL;
    }
}
