//package com.gateway.filter;
//
//import com.alibaba.fastjson.JSON;
//import com.alibaba.fastjson.JSONObject;
//import com.gateway.config.PlatformConfig;
//import io.netty.buffer.ByteBufAllocator;
//import io.netty.util.internal.StringUtil;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.cloud.gateway.filter.RouteToRequestUrlFilter;
//import org.springframework.cloud.gateway.route.Route;
//import org.springframework.cloud.gateway.support.BodyInserterContext;
//import org.springframework.cloud.gateway.support.DefaultServerRequest;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.core.io.buffer.DataBufferUtils;
//import org.springframework.core.io.buffer.NettyDataBufferFactory;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.BodyInserter;
//import org.springframework.web.reactive.function.BodyInserters;
//import org.springframework.web.reactive.function.server.ServerRequest;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.util.UriComponentsBuilder;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//import org.springframework.cloud.gateway.filter.factory.rewrite.CachedBodyOutputMessage;
//import org.springframework.http.HttpHeaders;
//import java.net.URI;
//import java.nio.CharBuffer;
//import java.nio.charset.StandardCharsets;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.concurrent.atomic.AtomicReference;
//
//import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.*;
//
//@Slf4j
//@RequiredArgsConstructor
////@Component
//public class MyRouteToRequestUrlFilter implements GlobalFilter, Ordered {
//    private static final String POST_METHOD = "POST";
//    private static final String GATEWAY_ROUTE_ATTR = "GATEWAY_ROUTE_ATTR";
//    private static final String GATEWAY_REQUEST_URL_ATTR = "GATEWAY_REQUEST_URL_ATTR";
//    private final RedisTemplate redisTemplate;
//    private final PlatformConfig platformConfig;
//    public static final String PAY = "pay_%s";
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//
//        String contentType = exchange.getRequest().getHeaders().getFirst("Content-Type");
//        String method = exchange.getRequest().getMethodValue();
//
//        if (contentType == null || !POST_METHOD.equalsIgnoreCase(method)) {
//            return chain.filter(exchange);
//        }
//
//        ServerRequest serverRequest = new DefaultServerRequest(exchange);
//        List<String> list = new ArrayList<>();
//        // 读取请求体
//        Mono<String> modifiedBody = serverRequest.bodyToMono(String.class)
//                .flatMap(body -> {
//                    log.info("body >>>>>>>> {}", body);
//                    //记录请求体日志
////                        final String nId = saveRequestOperLog(exchange, body);
//                    //记录日志id
//                    list.add(body);
//                    return Mono.just(body);
//                });
//        BodyInserter bodyInserter = BodyInserters.fromPublisher(modifiedBody, String.class);
//        HttpHeaders headers = new HttpHeaders();
//        headers.putAll(exchange.getRequest().getHeaders());
//        headers.remove(HttpHeaders.CONTENT_LENGTH);
//
//        CachedBodyOutputMessage outputMessage = new CachedBodyOutputMessage(exchange, headers);
//        return bodyInserter.insert(outputMessage, new BodyInserterContext())
//                .then(Mono.defer(() -> {
//                    ServerHttpRequestDecorator decorator = new ServerHttpRequestDecorator(
//                            exchange.getRequest()) {
//                        @Override
//                        public HttpHeaders getHeaders() {
//                            long contentLength = headers.getContentLength();
//                            HttpHeaders httpHeaders = new HttpHeaders();
//                            httpHeaders.putAll(super.getHeaders());
//                            httpHeaders.put("traceId",list);
//                            if (contentLength > 0) {
//                                httpHeaders.setContentLength(contentLength);
//                            } else {
//                                httpHeaders.set(HttpHeaders.TRANSFER_ENCODING, "chunked");
//                            }
//                            return httpHeaders;
//                        }
//
//                        @Override
//                        public Flux<DataBuffer> getBody() {
//                            return outputMessage.getBody();
//                        }
//                    };
//
//                    Route route = exchange.getAttribute(GATEWAY_ROUTE_ATTR);
//                    if (route == null) {
//                        return chain.filter(exchange);
//                    }
//
//                    URI uri = exchange.getRequest().getURI();
//                    boolean encoded = containsEncodedParts(uri);
//
//                    JSONObject jsonObject = JSON.parseObject(list.get(0));
//                    log.info("request data >>>> {}", jsonObject);
//                    URI routeUri = route.getUri();
//                    String host = routeUri.getHost();
//                    String payinMerchantOperationNumber = jsonObject.getString("payinMerchantOperationNumber");
//
//                    log.info("request host >>>> {}", host);
//                    log.info("request url >>>> {}", uri.toString());
//                    if(StringUtils.endsWith(uri.toString(), "/payout/monnet")){
//                        payinMerchantOperationNumber = jsonObject.getString("transactionid");
//                    }
//
//                    String redisKey = String.format(PAY, payinMerchantOperationNumber);
//                    if(redisTemplate.hasKey(redisKey)){
//                        String platform = (String)redisTemplate.opsForValue().get(redisKey);
//                        if(StringUtils.isNotBlank(platform) && !"-".equals(platform)){
//                            host = platformConfig.getPlatform().get(platform);
//                        }
//                    } else {
//                        if(StringUtils.endsWith(payinMerchantOperationNumber, "_ios")){
//                            host = platformConfig.getPlatform().get("ios");
//                        }
//                    }
//                    log.info("request host >>>> {}", host);
//                    URI mergedUrl = UriComponentsBuilder.fromUri(uri)
//                            // .uri(routeUri)
//                            .scheme(routeUri.getScheme()).host(host)
//                            .port(routeUri.getPort()).build(encoded).toUri();
//                    log.info("url >>>>> {}", mergedUrl);
//                    exchange.getAttributes().put(GATEWAY_REQUEST_URL_ATTR, mergedUrl);
//                    return chain.filter(exchange.mutate().request(decorator).build());
//                }));
//    }
//
//    @Override
//    public int getOrder() {
//        return RouteToRequestUrlFilter.ROUTE_TO_URL_FILTER_ORDER + 1;
//    }
//}
