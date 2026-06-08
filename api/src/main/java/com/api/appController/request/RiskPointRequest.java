package com.api.appController.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * 风控打点生产者request
 * @Author dongshiji
 * @Date 2023/5/16 15:45
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RiskPointRequest {
    // 事件名称
    @Schema(description = "事件名称")
    private String optType;
    // 客户id
    @Schema(description = "客户id")
    private Long custInfoId;
    // appSsid
    @Schema(description = "appSsid")
    private String appSsid;
    // Gaid
    @Schema(description = "gaid")
    private String gaid;
    // 真实IP
    @Schema(description = "真实IP")
    private String ipAddress;
    // 经纬度
    @Schema(description = "经纬度")
    private String lbs;
    // 打点时间
    @Schema(description = "打点时间")
    private Date createTime;
    // 1个人信息，2工作信息，3联系人信息，4身份信息，5收款信息
    @Schema(description = "1个人信息，2工作信息，3联系人信息，4身份信息，5收款信息")
    private Integer pageType;
}
