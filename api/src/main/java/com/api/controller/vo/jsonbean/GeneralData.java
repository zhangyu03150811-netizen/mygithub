package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;
@Data
public class GeneralData {
    private String gaid;
    private String and_id;
    private String phone_type;
    private String mac;
    private String locale_iso_3_language;
    private String locale_display_language;
    private String locale_iso_3_country;
    private String imei;
    private String phone_number;
    private String network_operator_name;
    private String network_type;
    private String time_zone_id;
    private String language;
    private Boolean is_using_proxy_port;
    private Boolean is_using_vpn;
    private Boolean is_usb_debug;
    private Long elapsedRealtime;
    private Long currentSystemTime;
    private Long uptimeMillis;
    private List<SensorList> sensor_list;
}