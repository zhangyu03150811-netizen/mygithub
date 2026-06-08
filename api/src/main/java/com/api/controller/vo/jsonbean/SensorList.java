package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class SensorList {
    private String type;
    private String name;
    private String version;
    private String vendor;
    private String maxRange;
    private String minDelay;
    private String power;
    private String resolution;
}