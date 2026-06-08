package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;
@Data
public class Network {
    private Wifi current_wifi;
    private String IP;
    private String wifi_count;
    private List<Wifi> configured_wifi;
}