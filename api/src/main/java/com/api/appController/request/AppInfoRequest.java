package com.api.appController.request;

import lombok.Data;

@Data
public class AppInfoRequest {

    private String appName;
    //包名
    private String appPackageName;
    //logo
    private String logoUrl;
    //说明链接
    private String showUrl;

    private String key;

    private String type;

}
