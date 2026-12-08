package com.sky.properties;

/**
 * 阿里云OSS的密钥文件
 */
//@Component
//@ConfigurationProperties(prefix = "sky.aliyunOSS")
//@Data
public class OSSProperties {

    /**
     * AccessKeyId，从环境变量 ALIYUN_OSS_AK 读取（禁止硬编码提交）
     */
    public static final String ACCESS_KEY_ID = resolve("ALIYUN_OSS_AK");
    public static final String ENDPOINT =  "oss-cn-shenzhen.aliyuncs.com";
    /**
     * AccessKeySecret，从环境变量 ALIYUN_OSS_SK 读取（禁止硬编码提交）
     */
    public static final String ACCESS_KEY_SECRET = resolve("ALIYUN_OSS_SK");
    public static final String BUCKET_NAME = "sky-take-out-weikai";
    public static final String REGION = "cn-shenzhen";

    /**
     * 优先读环境变量，其次读 JVM 系统属性；都没有则给出明确提示
     */
    private static String resolve(String key) {
        String value = System.getenv(key);
        if (value == null || value.isBlank()) {
            value = System.getProperty(key);
        }
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "缺少 OSS 密钥配置，请设置环境变量或启动参数：" + key);
        }
        return value;
    }
}
