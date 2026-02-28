package com.sky.domain.dto.report;

import io.swagger.v3.oas.annotations.media.Schema;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Schema(description = "数据统计接口时需要的数据")
public record DataOverViewQueryDTO(
        @Schema(description = "起始日期")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate begin,

        @Schema(description = "结束日期")
        @DateTimeFormat(pattern = "yyyy-MM-dd")
        LocalDate end
) {
}
