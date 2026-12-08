package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 微信小程序配置
 * appid 与 secret 写在 application-dev.yml / application-pro.yml 中，
 * 这两个文件不提交仓库（见根目录 .gitignore）
 */
@Component
@ConfigurationProperties(prefix = "sky.wechat")
@Data
public class WXProperties {

    /**
     * 小程序 AppID
     */
    private String appid;

    /**
     * 小程序 AppSecret
     */
    private String secret;
}
