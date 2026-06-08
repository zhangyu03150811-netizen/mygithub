package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class BatteryStatus {
    private String is_charging;
    private String battery_pct;
    private String is_usb_charge;
    private String is_ac_charge;
}