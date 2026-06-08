package com.gateway.config;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

//@Configuration
@RefreshScope
public class AutoConfig {

    @Value("${gate.ignore.startWithAnon}")
    @Getter
    private String startWithAnon;

    @Value("${gate.ignore.startWithVer}")
    @Getter
    private String startWithVer;

    @Value("${gate.ignore.startWithOpen}")
    @Getter
    private String startWithOpen;

    @Value("${zuul.prefix}")
    @Getter
    private String zuulPrefix;

    @Value("${api.secret}")
    @Getter
    private String apisecret;

    @Value("${customer.clientId}")
    @Getter
    private String customerClientId;
    @Value("${web.clientId}")
    @Getter
    private String webClientId;

    @Value("${collection.clientId}")
    @Getter
    private String collectionClientId;




}
