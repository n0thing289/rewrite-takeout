package com.sky.domain.vo.workspace;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "查询订单管理数据vo")
@Data
public class OrderOverViewVO {
    @Schema(description = "全部订单")
    private Long allOrders;
    @Schema(description = "已取消数量")
    private Long cancelledOrders;
    @Schema(description = "已完成数量")
    private Long completedOrders;
    @Schema(description = "待派送数量")
    private Long deliveredOrders;
    @Schema(description = "待接单数量")
    private Long waitingOrders;
}
