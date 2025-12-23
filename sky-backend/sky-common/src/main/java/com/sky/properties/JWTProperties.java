package com.sky.properties;

/**
 * 存放jwt过期时间、密钥的配置
 */
public class JWTProperties {
    public static final String SECRET_KEY = "dnwndkjnwjbwkbfwjkbwj";
    public static final Long EXPIRES_TIME = System.currentTimeMillis() + time.mouth;//单位：分钟

    public static final String EMP_ID = "empId";
    public static final String USER_ID = "userId";



    static class time{
        public static final Long min = 1000*60L;//1分钟
        public static final Long halfHour = min * 30;
        public static final Long hour = min * 60;
        public static final Long day = hour * 24;
        public static final Long week = day * 7;
        public static final Long mouth = week * 4;
    }
}
