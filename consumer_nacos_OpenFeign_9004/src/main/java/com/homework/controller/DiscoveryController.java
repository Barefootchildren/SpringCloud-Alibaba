package com.homework.controller;

import jakarta.annotation.Resource;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/discovery")
public class DiscoveryController {
    @Resource
    private DiscoveryClient discoveryClient;
    @GetMapping
    public void showDiscoveryInfo(){
        List<String> services = discoveryClient.getServices();
        services.forEach(serviceName -> {
            discoveryClient.getInstances(serviceName).forEach(instance -> {
                System.out.println(instance.getServiceId() + ":" + instance.getHost() + ":" + instance.getPort()+ ":" + instance.getUri());
            });
        });
    }
}
