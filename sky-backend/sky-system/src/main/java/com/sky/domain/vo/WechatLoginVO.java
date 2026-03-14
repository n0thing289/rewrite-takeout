package com.sky.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 调用wx登陆服务接口时返回的参数vo
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class WechatLoginVO {
    private String session_key;
    private String union;
    private String openid;
    private Integer errcode;
    private String errmsg;
}
