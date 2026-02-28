package com.sky.domain.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


/**
 * 用户统计vo
 */
@Schema(description = "用户统计vo")
@Data
public class UserStatisticVO {
    private String dateList;
    private String newUserList;
    private String totalUserList;
}
