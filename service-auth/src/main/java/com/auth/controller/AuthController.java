package com.auth.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@RequestMapping("/auth")
public interface AuthController {

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    @ResponseBody
    String login();

}
