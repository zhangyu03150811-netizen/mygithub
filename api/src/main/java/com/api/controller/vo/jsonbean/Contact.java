package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

import java.util.List;
@Data
public class Contact {
    private Long last_time_contacted;
    private String number;
    private String contact_display_name;
    private String times_contacted;
    private Long up_time;
    private Long lastUsedTime;
    private String source;
    private List<String> group;
}