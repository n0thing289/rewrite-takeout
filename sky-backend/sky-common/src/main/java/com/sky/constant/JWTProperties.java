package com.sky.constant;


public class JWTProperties {
    public static final String SECRET_KEY = "dnwndkjnwjbwkbfwjkbwj";
    public static final Long EXPIRES_TIME = System.currentTimeMillis() + 30L *(1000*60);//单位：分钟

    public static final String EMP_ID = "empId";
    public static final String USER_ID = "userId";
}
