package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Calendar {
    private String eventTitle;
    private String description;
    private String location;
    private String startTime;
    private String endTime;
}