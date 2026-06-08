package com.api.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
/**
 * @author zhangyu
 */
@Slf4j
@RestController
@RequestMapping("notify/af")
public class AFCommonController {

    @ResponseBody
    @RequestMapping(value = "/{appSsid}", method = RequestMethod.POST)
    public String afCallBack(@RequestBody String request, @PathVariable("appSsid") String appSsid) {
        log.info("af >>>>>>> " + request + ">>> appssid >>>" + appSsid);
        return "success";
    }
}
