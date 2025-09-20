package com.homework.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RefreshScope
public class TestConfigController {
    @Value("${users.name}")
    private String name;
    @Value("${users.age}")
    private Integer age;
    @GetMapping
    public String test() {
        return "name:" + name + " age:" + age;
    }
}
