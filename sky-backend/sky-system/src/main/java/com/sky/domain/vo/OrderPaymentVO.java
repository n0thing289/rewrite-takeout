package com.sky.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 订单支付vo
 */
@Schema(description = "订单支付vo")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderPaymentVO {
    /**
     * 随机字符串
     */
    @Schema(description = "随机字符串")
    private String nonceStr;
    /**
     * 签名
     */
    @Schema(description = "签名")
    private String paySign;
    /**
     * 时间戳
     */
    @Schema(description = "时间戳")
    private String timeStamp;
    /**
     * 签名算法
     */
    @Schema(description = "签名算法")
    private String signType;
    /**
     * 统一下单接口返回的 prepay_id 参数值
     */
    @Schema(description = "统一下单接口返回的 prepay_id 参数值")
    private String packageStr;
}