package com.coder;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class GetwayDemoApplication7002 {

    public static void main(String[] args) {
        SpringApplication.run(GetwayDemoApplication7002.class, args);
    }
    @Bean
// 路由定位器，用于定义应用程序的路由规则
    public RouteLocator customRouteLocator(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("consumer_route",
                        r -> r.path("/consumer/**") // 定义消费者路由，匹配路径为"/consumer/**"
                                .filters(f -> f.stripPrefix(1)) // 去除路径中的第一个前缀
                                .uri("http://localhost:9002")) // 目标URI为本地主机的9002端口
                .route(r -> r.path("/sohu") // 定义路由，匹配路径为"/sohu"
                        .filters(f -> f.stripPrefix(1)) // 去除路径中的第一个前缀
                        .uri("https://www.sohu.com")) // 目标URI为"Sohu"网站
                .route(r -> r.path("/baidu") // 定义路由，匹配路径为"/baidu"
                        .filters(f -> f.stripPrefix(1)) // 去除路径中的第一个前缀
                        .uri("https://www.baidu.com")) // 目标URI为"Baidu"网站
                .build(); // 构建路由规则
    }

}
