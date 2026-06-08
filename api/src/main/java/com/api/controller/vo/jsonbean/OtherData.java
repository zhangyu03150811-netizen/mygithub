package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class OtherData {
    private String root_jailbreak;
    private String last_boot_time;
    private String keyboard;
    private String simulator;
    private String dbm;
    private String total_boot_time;
    private String total_boot_time_wake;
}