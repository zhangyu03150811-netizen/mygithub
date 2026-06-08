package com.api.controller.vo.jsonbean;

import lombok.Data;
@Data
public class Wifi {
    private String bssid;
    private String ssid;
    private String mac;
    private String name;
}