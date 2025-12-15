package com.sky.domain.dto;

import com.sky.validation.groups.UpdateEmployeeGroup;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * 新增/编辑员工dto
 * @param id
 * @param idNumber
 * @param name
 * @param phone
 * @param sex
 * @param username
 */
@Schema(description = "新增/编辑员工dto")
public record EmployeeFormDTO(
        @Schema(description = "主键")
        @NotNull(message = "id不能为空", groups = UpdateEmployeeGroup.class)
        Long id,

        @Schema(description = "身份证号")
        @NotBlank(message = "身份证号不能为空")
        @Size(min = 15, max = 18, message = "身份证号不正确")
        String idNumber,

        @Schema(description = "姓名")
        @NotBlank(message = "姓名不能为空")
        @Size(max = 32, message = "姓名最长32个字符")
        String name,

        @Schema(description = "手机号")
        @NotBlank(message = "手机号不能为空")
        @Size(min = 11, max = 11, message = "手机号不正确")
        String phone,

        @Schema(description = "性别")
        @NotBlank(message = "性别不能为空")
        @Size(max = 1, message = "性别超出长度")
        String sex,

        @Schema(description = "用户名")
        @NotBlank(message = "用户名不能为空")
        @Size(max = 32, message = "用户名最长32个字符")
        String username
) {
}
