package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 员工登陆vo
 */
@Data
@Schema(description = "员工登陆vo")
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EmployeeLoginVO {
    /**
     * 主键值
     */
    @Schema(description = "主键值")
    private Long id;
    /**
     * 姓名
     */
    @Schema(description = "姓名")
    private String name;
    /**
     * jwt令牌
     */
    @Schema(description = "jwt令牌")
    private String token;
    /**
     * 用户名
     */
    @Schema(description = "用户名")
    private String userName;
}
