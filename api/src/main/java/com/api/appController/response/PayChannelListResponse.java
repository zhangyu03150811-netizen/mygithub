package com.api.appController.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class PayChannelListResponse {
    @Schema(description = "支付通道code,\n" +
            "墨西哥:\n" +
            "stp开头为:stp支付(后台可配置多个),\n" +
            "oxxo开头为:oxxo支付(后台可配置多个),\n" +
            "mppay: mppay支付")
    private String payChannel;
    @Schema(description = "支付通道名称")
    private String payChannelName;
    @Schema(description = "为1时浏览器打开")
    private String browserOpen;
    @Schema(description = "支付通道logo图片地址")
    private String payBannerUrl;
    @Schema(description = "支付引导链接")
    private String payGuideUrl;
}
