package com.api.appController.response;

import lombok.Data;

@Data
public class GetPayInfoInstallmentResponse {
    private String payType;
    private String payChannel;
    private String expire;
    private String vaNumber;
    private String linkUrl;
    private String browserOpen;

    private String data;
}
