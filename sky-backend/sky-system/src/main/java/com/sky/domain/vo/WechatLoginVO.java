package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 调用wx登陆服务接口时返回的参数vo
 *
 * @author 28927
 * @date 2026/03/17
 */
@Schema(description = "调用wx登陆服务接口时返回的参数vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class WechatLoginVO {

    /**
     * 会话密钥
     */
    @Schema(description = "会话密钥")
    private String session_key;
    /**
     * 用户在开放平台的唯一标识符，若当前小程序已绑定到微信开放平台帐号下会返回
     */
    @Schema(description = "用户在开放平台的唯一标识符，若当前小程序已绑定到微信开放平台帐号下会返回")
    private String unionid;
    /**
     * 用户唯一标识
     */
    @Schema(description = "用户唯一标识")
    private String openid;
    /**
     * 错误码，请求失败时返回
     */
    @Schema(description = "错误码，请求失败时返回")
    private Integer errcode;
    /**
     * 错误信息，请求失败时返回
     */
    @Schema(description = "错误信息，请求失败时返回")
    private String errmsg;
}
