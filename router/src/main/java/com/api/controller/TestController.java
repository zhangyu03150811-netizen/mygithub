package com.api.controller;

import com.api.controller.vo.TestVo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/")
public interface TestController {

    @RequestMapping(value = "/test", method = RequestMethod.POST)
    @ResponseBody
    String test(TestVo request);

}
