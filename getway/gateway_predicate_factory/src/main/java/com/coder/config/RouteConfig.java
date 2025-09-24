package com.coder.config;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RouteConfig {
/*    @Bean
    public RouteLocator weightRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("weight_high_route", r -> r.weight("group1", 8)
                        .and()
                        .path("/search")
                        .filters(f -> f.stripPrefix(1))
                        .uri("https://www.baidu.com"))
                .route("weight_low_route", r -> r.weight("group1", 2)
                        .and()
                        .path("/search")
                        .filters(f -> f.stripPrefix(1))
                        .uri("https://www.sogou.com"))
                .build();
    }*/

/*    @Bean
    public RouteLocator queryRouteLocator(RouteLocatorBuilder builder) {
            *//* return builder.routes()
            .route("query_route",r->r.query("color")
            .filters(f->f.stripPrefix(1))
            .uri("lb://consumer-service-nacos"))
            .build();*//*
        return builder.routes()
                .route("query_route",r->r.query("color","gr.*")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/

    /*@Bean
    public RouteLocator pathRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("path_route",r->r.path("/red/{a}","/blue/{b}")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
    /*@Bean
    public RouteLocator methodRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("method_route",r->r.method("GET","POST","DELETE")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator hostRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("host_route",r->r.host("**.test.com","**.test.org")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
/*    @Bean
    public RouteLocator headerRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("header_route",r->r.header("X-Request-Id",
                                "\\d.*")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
    /*@Bean
    public RouteLocator cookieRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("after_route",r->r.cookie("name","zhang.*")
                        .filters(f->f.stripPrefix(1))
                        .uri("lb://consumer-service-nacos"))
                .build();
    }*/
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
