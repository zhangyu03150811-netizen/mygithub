//package com.gateway.filter;
//
//import com.alibaba.fastjson.JSON;
//import com.alibaba.fastjson.JSONObject;
//import com.gateway.config.AfRouterConfig;
//import com.gateway.config.PlatformConfig;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.cloud.gateway.filter.RouteToRequestUrlFilter;
//import org.springframework.cloud.gateway.filter.factory.rewrite.CachedBodyOutputMessage;
//import org.springframework.cloud.gateway.route.Route;
//import org.springframework.cloud.gateway.support.BodyInserterContext;
//import org.springframework.cloud.gateway.support.DefaultServerRequest;
//import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
//import org.springframework.stereotype.Component;
//import org.springframework.web.reactive.function.BodyInserter;
//import org.springframework.web.reactive.function.BodyInserters;
//import org.springframework.web.reactive.function.server.ServerRequest;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.util.UriComponentsBuilder;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//import java.net.URI;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.containsEncodedParts;
//
///**
// * AF 网关分发
// */
//@Slf4j
////@Component
//public class MyRouteToRequestUrlV3Filter implements GlobalFilter, Ordered {
//    private static final String POST_METHOD = "POST";
////    @Autowired
//    private AfRouterConfig afRouterConfig;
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
//                    Route route = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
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
//                    // {"install_time":"2025-04-29 06:27:18.210","af_c_id":"21778819812","app_version":"2.0.0","media_source":"googleadwords_int","af_adset_id":"168567771485","attributed_touch_time":"2025-04-29 06:26:32.696","af_ad_type":"ClickToDownload","advertising_id":"7b52e889-dda7-4660-9da1-f6cbc4f18d0f","event_source":"SDK","api_version":"2.0","country_code":"TZ","attributed_touch_type":"click","af_adset":"Ad group 2 1023","bundle_id":"com.credsimpli.loan.bellona.magnum.pesam.crescent.raznosimo.credit9.cred.loan","campaign":"LF_TG_241007_UAC_GP_01","event_name":"install","af_channel":"ACI_Display","is_retargeting":false,"app_id":"com.credsimpli.loan.bellona.magnum.pesam.crescent.raznosimo.credit9.cred.loan","event_time":"2025-04-29 06:27:18.210"}
//                    String country = jsonObject.getString("country_code");
//
//                    log.info("request host >>>> {}", host);
//                    log.info("request url >>>> {}", uri);
//
//                    String urlhost = afRouterConfig.getRouterUrl().get(country);
//                    if(StringUtils.isNotBlank(urlhost)){
//                        host = urlhost;
//                    }
//                    log.info("request host >>>> {}", urlhost);
//                    URI mergedUrl = UriComponentsBuilder.fromUri(uri)
//                            // .uri(routeUri)
//                            .scheme(routeUri.getScheme()).host(host)
//                            .port(routeUri.getPort()).build(encoded).toUri();
//                    log.info("url >>>>> {}", mergedUrl);
//                    exchange.getAttributes().put(ServerWebExchangeUtils.GATEWAY_REQUEST_URL_ATTR, mergedUrl);
//                    return chain.filter(exchange.mutate().request(decorator).build());
//                }));
//    }
//
//    @Override
//    public int getOrder() {
//        return RouteToRequestUrlFilter.ROUTE_TO_URL_FILTER_ORDER + 1;
//    }
//}
