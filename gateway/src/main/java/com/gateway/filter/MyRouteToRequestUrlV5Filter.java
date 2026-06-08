//package com.gateway.filter;
//
//import com.gateway.config.CountryRouterConfig;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.lang3.StringUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.cloud.gateway.filter.GatewayFilterChain;
//import org.springframework.cloud.gateway.filter.GlobalFilter;
//import org.springframework.cloud.gateway.filter.RouteToRequestUrlFilter;
//import org.springframework.cloud.gateway.route.Route;
//import org.springframework.cloud.gateway.support.ServerWebExchangeUtils;
//import org.springframework.core.Ordered;
//import org.springframework.http.HttpHeaders;
//import org.springframework.stereotype.Component;
//import org.springframework.web.server.ServerWebExchange;
//import org.springframework.web.util.UriComponentsBuilder;
//import reactor.core.publisher.Mono;
//import java.net.URI;
//import java.util.List;
//import static org.springframework.cloud.gateway.support.ServerWebExchangeUtils.containsEncodedParts;
//
///**
// * 网关分发
// */
//@Slf4j
//@RequiredArgsConstructor
//@Component
//public class MyRouteToRequestUrlV5Filter implements GlobalFilter, Ordered {
//    private final static String COUNTRY_HEADER = "x-region";
//    @Autowired
//    private CountryRouterConfig countryRouterConfig;
//    @Override
//    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
//        HttpHeaders headers = new HttpHeaders();
//        headers.putAll(exchange.getRequest().getHeaders());
//
//        Route route = exchange.getAttribute(ServerWebExchangeUtils.GATEWAY_ROUTE_ATTR);
//        if (route == null) {
//            return chain.filter(exchange);
//        }
//
//        URI uri = exchange.getRequest().getURI();
//        boolean encoded = containsEncodedParts(uri);
//
//        URI routeUri = route.getUri();
//        String host = routeUri.getHost();
//
//        log.info("request host >>>> {}", host);
//        log.info("request url >>>> {}", uri);
//        List<String> country = headers.get(COUNTRY_HEADER);
//        String urlhost = countryRouterConfig.getRouterUrl().get(country.get(0));
//        if(StringUtils.isNotBlank(urlhost)){
//            host = urlhost;
//        }
//        log.info("request host >>>> {}", urlhost);
//
//        URI mergedUrl = UriComponentsBuilder.fromUri(uri)
//                .scheme(routeUri.getScheme()).host(host)
//                .port(routeUri.getPort()).build(encoded).toUri();
//        log.info("url >>>>> {}", mergedUrl);
//        exchange.getAttributes().put(ServerWebExchangeUtils.GATEWAY_REQUEST_URL_ATTR, mergedUrl);
//        return chain.filter(exchange);
//    }
//
//    @Override
//    public int getOrder() {
//        return RouteToRequestUrlFilter.ROUTE_TO_URL_FILTER_ORDER + 1;
//    }
//}
