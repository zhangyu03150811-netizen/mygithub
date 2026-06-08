package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class Call {
    private Integer id;
    private Integer type;
    private Integer turnon;
    private String name;
    private String number;
    private Long date;
    private Long duration;
}