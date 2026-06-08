package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Hardware {
    private String device_name;
    private Integer sdk_version;
    private String release;
    private String model;
    private String brand;
    private String physical_size;
    private String serial_number;
    private Long production_date;
    private Integer device_height;
    private Integer device_width;
    private String board;
    private String cpu_num;
    private String imei1;
    private String imei2;
}