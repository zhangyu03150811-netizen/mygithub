package com.api.controller.vo.jsonbean;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;
@Data
public class PublicIp {
    private String first_ip;
    private String second_ip;
}