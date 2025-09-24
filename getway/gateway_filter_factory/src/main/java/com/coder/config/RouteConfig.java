package com.coder.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    /*@Bean
    public RouteLocator redirectToNacos(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/**")
                        .filters(f -> f.redirect(302,"http://www.baidu.com"))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
    /*@Bean
    public RouteLocator prefixPathRoute(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/**")
                        .filters(f -> f.prefixPath("/consumer"))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator addResponseHeader(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/consumer/**")
                        .filters(f -> f.addResponseHeader("X-Response-Color",
                                        "Blue")
                                .stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator addRequestParams(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/consumer/**")
                        .filters(f -> f.addRequestParameter("color", "red")
                                .stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator addRequestHeadersIfNotPresent(RouteLocatorBuilder
                                                              builder) {
        return builder.routes()
                .route(r -> r.path("/consumer/**")
                        .filters(f -> f.addRequestHeadersIfNotPresent("X-Request-Id:123456",
                                        "X-Request-Id:aaaaaa")
                                .addRequestHeadersIfNotPresent("X-Request-Color:red"))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator addRequestHeader(RouteLocatorBuilder builder ) {
        return builder.routes()
                .route(r -> r.path("/consumer/**")
                        .filters(f -> f.addRequestHeader("X-Request-Id",
                                        "123456")
                                .addRequestHeader("X-Request-Id","aaa"))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
}
