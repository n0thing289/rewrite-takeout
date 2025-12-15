package com.sky.domain.dto;

import com.sky.validation.ValidMsg;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 修改密码dto
 * @param empId
 * @param newPassword
 * @param oldPassword
 */
@Schema(description = "修改密码dto")
public record EditPasswordDTO(

        @Schema(description = "员工id")
        @NotNull(message = "员工id" + ValidMsg.NOT_NULL)
        Long empId,

        @Schema(description = "新密码")
        @NotBlank(message = "新密码" + ValidMsg.NOT_BlANK)
        String newPassword,

        @Schema(description = "旧密码")
        @NotBlank(message = "旧密码" + ValidMsg.NOT_BlANK)
        String oldPassword
) {
}
