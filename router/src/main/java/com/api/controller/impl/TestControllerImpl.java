package com.api.controller.impl;

import com.alibaba.fastjson.JSON;
import com.api.controller.TestController;
import com.api.controller.vo.TestVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Slf4j
@Controller
public class TestControllerImpl implements TestController {
    @Override
    public String test(TestVo request) {
        log.info("request data >> {}", JSON.toJSONString(request));
        return "SUCCESS";
    }
}
