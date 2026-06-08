package com.api.controller.vo.common;

import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterStyle;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
public class CommonRequset implements Serializable {
    @Parameter(hidden = true)
    private String appssidForApk;
    @Schema(description = "主键id",defaultValue = "1")
    private String appssid;
    private Long userId;
    private Long orderId;
    private String language;
    private String ip;
    private String deviceId;
    private String imei;
    private String versionName;
    private String channel;
    private String imageType;

    private String versionCode;

    private Integer pageIndex;
    private Integer pageSize;

    private String systemMode;

    private String googleMobileNo;
    private String googleGaid;
    private String googleUserAgent;

    private String ipAddress;
    private String mulFlag;

    /**
     * 标识是否为催收调用
     */
    private String collectionPayFlag;

    private String realIp;

    //加密的订单号
    @Parameter(hidden = true)
    private String token;
    // 1个人信息，2工作信息，3联系人信息，4身份信息，5收款信息
    private Integer pageType;
    // JSON、图片上传大小
    private String uploadSize;
    private String h5Token;

    private String appToken;
    /**
     * 订单结清状态 H5还款显示
     */
    private Integer settleStatus;
    /**
     * h5还款金额显示
     */
    private BigDecimal repayAmt;
    /**
     * 00-正常还款 01-展期
     */
    private String payType;

    /**
     * 共同体国家编码
     */
    private String unitCountryCode;
    /**
     * 1为分期，空或其他值为正常订单
     */
    private String orderType;
    /**
     *  -1 上包  0 返回上包产品
     */
    private String type;
    
}
