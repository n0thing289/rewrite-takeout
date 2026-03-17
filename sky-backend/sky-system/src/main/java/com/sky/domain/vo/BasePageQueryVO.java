package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Schema(description = "基本(通用)分页查询vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BasePageQueryVO<T> {
    /**
     * 总计
     */
    @Schema(description = "总计")
    private Long total;
    /**
     * 数据
     */
    @Schema(description = "数据")
    private List<T> records;
}
