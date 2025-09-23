package com.coder.config;

//@Configuration
public class RouteConfig {
    /*@Bean
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route(r -> r.path("/consumer/**")
                        .filters(f -> f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .route(r -> r.path("/sohu").filters(f -> f.stripPrefix(1))
                        .uri("https://www.sohu.com"))
                .route(r -> r.path("/baidu").filters(f -> f.stripPrefix(1))
                        .uri("https://www.baidu.com")).build();
    }*/
}
