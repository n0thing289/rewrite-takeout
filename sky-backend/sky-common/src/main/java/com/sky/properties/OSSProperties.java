package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 阿里云 OSS 配置
 * 密钥统一写在 application-dev.yml / application-pro.yml 中，
 * 这两个文件不提交仓库（见根目录 .gitignore）
 */
@Component
@ConfigurationProperties(prefix = "sky.aliyunoss")
@Data
public class OSSProperties {

    /**
     * AccessKeyId
     */
    private String aliyunKeyId;

    /**
     * AccessKeySecret
     */
    private String aliyunKeySecret;

    /**
     * Endpoint
     */
    private String endpoint = "oss-cn-shenzhen.aliyuncs.com";

    /**
     * Bucket 名称
     */
    private String bucketName = "sky-take-out-weikai";

    /**
     * 地域
     */
    private String region = "cn-shenzhen";
}
