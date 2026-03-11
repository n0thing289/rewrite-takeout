package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "订单支付vo")
public class OrderPaymentVO {
    private String nonceStr;
    private String paySign;
    private String timeStamp;
    private String signType;
    private String packageStr;
}
