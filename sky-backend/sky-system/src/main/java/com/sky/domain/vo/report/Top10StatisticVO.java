package com.sky.domain.vo.report;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 销量排名top10 vo
 */
@Schema(description = "销量排名top10 vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Top10StatisticVO {
    //商品名称列表，以逗号分隔
    private String nameList;
    //销量列表，以逗号分隔
    private String numberList;
}
