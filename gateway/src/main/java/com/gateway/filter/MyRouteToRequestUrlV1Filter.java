//package com.gateway.filter;
//
//import com.alibaba.fastjson.JSON;
//import com.gateway.config.PlatformConfig;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.cloud.gateway.filter.RouteToRequestUrlFilter;
//import org.springframework.core.Ordered;
//import org.springframework.core.io.buffer.DataBuffer;
//import org.springframework.core.io.buffer.DataBufferFactory;
//import org.springframework.core.io.buffer.DataBufferUtils;
//import org.springframework.data.redis.core.RedisTemplate;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.MediaType;
//import org.springframework.http.server.reactive.ServerHttpRequest;
//import org.springframework.http.server.reactive.ServerHttpRequestDecorator;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import reactor.core.publisher.Flux;
//import reactor.core.publisher.Mono;
//
//import java.net.URI;
//import java.nio.charset.StandardCharsets;
//
//@Slf4j
//@RequiredArgsConstructor
////@Component
//public class MyRouteToRequestUrlV1Filter implements GlobalFilter, Ordered {
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        ServerHttpRequest request = exchange.getRequest();
//        MediaType contentType = request.getHeaders().getContentType();
//        if (MediaType.MULTIPART_FORM_DATA.includes(contentType)) {
//            return chain.filter(exchange);
//        }
//        return DataBufferUtils.join(request.getBody()).map(dataBuffer -> {
//                    byte[] bytes = new byte[dataBuffer.readableByteCount()];
//                    dataBuffer.read(bytes);
//                    DataBufferUtils.release(dataBuffer);
//                    String bodyStr = new String(bytes, StandardCharsets.UTF_8);
//
//                    if (!MediaType.APPLICATION_JSON.includes(contentType)) {
//                        exchange.getFormData().doOnNext(formdata -> {
//                            log.info("formdata >>>> {}", JSON.toJSONString(formdata));
//                        });
//                    }
//
//                    return bodyStr;
//                })
//                .flatMap(bodyStr -> {
//                    URI uri = exchange.getRequest().getURI();
//                    log.info("uri >>>> {}", uri.toString());
//                    log.info("data >>>> {}", bodyStr);
//                    ServerHttpRequest modifiedRequest = createModifiedRequest(exchange, bodyStr);
//
//                    return chain.filter(exchange.mutate().request(modifiedRequest).build());
//                });
//    }
//
//    private ServerHttpRequest createModifiedRequest(ServerWebExchange exchange, String modifiedBody) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.putAll(exchange.getRequest().getHeaders());
//        headers.remove(HttpHeaders.CONTENT_LENGTH);
//
//        DataBufferFactory bufferFactory = exchange.getResponse().bufferFactory();
//        Flux<DataBuffer> body = Flux.just(bufferFactory.wrap(modifiedBody.getBytes(StandardCharsets.UTF_8)));
//
//        ServerHttpRequestDecorator decorator = new ServerHttpRequestDecorator(exchange.getRequest()) {
//            @Override
//            public HttpHeaders getHeaders() {
//                long contentLength = headers.getContentLength();
//                HttpHeaders httpHeaders = new HttpHeaders();
//                httpHeaders.putAll(super.getHeaders());
//                if (contentLength > 0) {
//                    httpHeaders.setContentLength(contentLength);
//                } else {
//                    httpHeaders.set(HttpHeaders.TRANSFER_ENCODING, "chunked");
//                }
//                return httpHeaders;
//            }
//
//            @Override
//            public Flux<DataBuffer> getBody() {
//                return body;
//            }
//        };
//
//        return decorator;
//    }
//
//
//    @Override
//    public int getOrder() {
//        return RouteToRequestUrlFilter.ROUTE_TO_URL_FILTER_ORDER + 1;
//    }
//}
