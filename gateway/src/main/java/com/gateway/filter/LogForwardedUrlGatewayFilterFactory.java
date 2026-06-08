//package com.gateway.filter;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilter;
//import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
//import org.springframework.stereotype.Component;
//
//@Slf4j
////@Component
//public class LogForwardedUrlGatewayFilterFactory extends AbstractGatewayFilterFactory {
//    @Override
//    public GatewayFilter apply(Object config) {
//        return (exchange, chain) -> {
//            // 获取最终的目标 URL
//            log.info("Request URI: {}", exchange.getRequest().getURI());
//            String forwardedUrl = exchange.getAttribute("org.springframework.cloud.gateway.support.ServerWebExchangeUtils.gatewayRequestUrl").toString();
//            log.info("Forwarded URL: " + forwardedUrl);
//
//            // 继续处理链
//            return chain.filter(exchange);
//        };
//    }
//}
