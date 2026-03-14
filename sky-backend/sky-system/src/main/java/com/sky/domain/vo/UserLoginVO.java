package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "c端用户微信小程序登陆vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginVO {
    @Schema(description = "用户id")
    private Long id;
    @Schema(description = "微信用户openid")
    private String openid;
    @Schema(description = "jwt令牌")
    private String token;
}