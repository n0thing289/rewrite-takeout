package com.sky.properties;

/**
 * 阿里云OSS的密钥文件
 */
//@Component
//@ConfigurationProperties(prefix = "sky.aliyunOSS")
//@Data
public class OSSProperties {

    /**
     * AccessKeyId
     */
    public static final String ACCESS_KEY_ID = "YOUR_ALIYUN_OSS_AK_ID";
    public static final String ENDPOINT =  "oss-cn-shenzhen.aliyuncs.com";
    public static final String ACCESS_KEY_SECRET = "YOUR_ALIYUN_OSS_AK_SECRET";
    public static final String BUCKET_NAME = "sky-take-out-weikai";
    public static final String REGION = "cn-shenzhen";
}
