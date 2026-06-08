//package com.gateway.filter;
//
//import com.gateway.config.AutoConfig;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang.StringUtils;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Mono;
//
//@Slf4j
//@RequiredArgsConstructor
////@Component
//public class AccessFilter implements GlobalFilter, Ordered {
//
//    private final AutoConfig autoConfig;
//
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//
//        // 请求url
//        String uri = request.getURI().getPath();
//        if (isStartWithOpen(uri)) {
//            return null;
//        }
//        log.info("API请求路径======>{}", uri);
//
//        String token = request.getHeaders().getFirst("token");
//        String clientId = request.getHeaders().getFirst("client-id");
//        if (StringUtils.isBlank(clientId)) {
//            return authErrorResponse(exchange);
//        }
//        if (StringUtils.isBlank(token)) {
//            return authErrorResponse(exchange);
//        }
//
//        ServerHttpRequest requestM = request.mutate()
//                .header("token", "c:user:token:" + token)
//                .header("client-id", request.getHeaders().getFirst("client-id"))
//                .build();
//        ServerWebExchange successExchange = exchange.mutate()
//                .request(requestM).build();
//        return chain.filter(successExchange);
//    }
//
//    @Override
//    public int getOrder() {
//        return 0;
//    }
//
//
//    private boolean isStartWithOpen(String requestUri) {
//        boolean flag = false;
//        for (String s : autoConfig.getStartWithOpen().split(",")) {
//            if (requestUri.contains(s)) {
//                return true;
//            }
//        }
//        return flag;
//    }
//
//    private Mono<Void> authErrorResponse(ServerWebExchange exchange){
//        ServerHttpResponse response = exchange.getResponse();
//        response.setStatusCode(HttpStatus.UNAUTHORIZED);
//        return response.setComplete();
//    }
//
//}
