package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Sms {
    private String phone;
    private String content;
    private Long time;
    private Integer type;
    private Integer _id;
    private Long date_sent;
    private Integer read;
    private Integer seen;
    private Integer status;
    private Integer person;
}