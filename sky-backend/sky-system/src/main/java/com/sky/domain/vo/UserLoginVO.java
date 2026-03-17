package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * c端用户微信小程序登陆vo
 * @author 28927
 * @date 2026/03/17
 */
@Schema(description = "c端用户微信小程序登陆vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserLoginVO {
    /**
     * 用户id
     */
    @Schema(description = "用户id")
    private Long id;
    /**
     * 微信用户openid
     */
    @Schema(description = "微信用户openid")
    private String openid;
    /**
     * jwt令牌
     */
    @Schema(description = "jwt令牌")
    private String token;
}