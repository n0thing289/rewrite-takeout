package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "员工登陆vo")
public class EmployeeLoginVO {
    @Schema(description = "主键值")
    private Long id;
    @Schema(description = "姓名")
    private String name;
    @Schema(description = "jwt令牌")
    private String token;
    @Schema(description = "用户名")
    private String userName;
}
