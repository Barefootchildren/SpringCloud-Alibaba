package com.coder.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
    @Bean
    public RouteLocator cookieRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("after_route",r->r.cookie("name","zhang.*")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }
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
        /*@Bean
    public RouteLocator afterRouteLocator(RouteLocatorBuilder builder) {
        LocalDateTime date = LocalDateTime.now();
        ZonedDateTime time = date.plusDays(5).atZone(ZoneId.systemDefault());
        return builder.routes()
                .route("between_route",r->r.after(time)
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
    /*@Bean
    public RouteLocator beforeRouteLocator(RouteLocatorBuilder builder) {
        LocalDateTime date = LocalDateTime.now();
        ZonedDateTime time = date.minusDays(3).atZone(ZoneId.systemDefault());
        return builder.routes()
                .route("between_route",r->r.before(time)
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator betweenRouteLocator(RouteLocatorBuilder builder) {
        LocalDateTime date = LocalDateTime.now();
        ZonedDateTime time1 = date.minusDays(5).atZone(ZoneId.systemDefault());
        ZonedDateTime time2 = date.plusDays(5).atZone(ZoneId.systemDefault());
        return builder.routes()
                .route("between_route",r->r.between(time1,time2)
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
}
