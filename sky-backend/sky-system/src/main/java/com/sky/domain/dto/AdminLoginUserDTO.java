package com.sky.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;

/**
 * 用户登录dto
 * @param username
 * @param password
 */
@Schema(description = "用户登录dto")
public record AdminLoginUserDTO(
        @Schema(description = "用户名")
        @NotBlank(message = "用户名不能为空")
        @Max(value = 32, message = "用户名最长32个字符")
        String username,

        @Schema(description = "密码")
        @NotBlank(message = "密码不能为空")
        String password
) {
}
