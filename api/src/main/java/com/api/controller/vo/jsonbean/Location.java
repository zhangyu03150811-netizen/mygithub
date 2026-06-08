package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Location {
    private String gps_address_city;
    private String gps_address_province;
    private String gps_address_street;
    private Gps gps;
}