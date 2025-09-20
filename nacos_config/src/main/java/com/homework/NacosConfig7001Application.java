package com.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.ConfigurableEnvironment;

@SpringBootApplication
public class NacosConfig7001Application {

    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(NacosConfig7001Application.class, args);
        ConfigurableEnvironment environment = context.getEnvironment();
        String usersname = environment.getProperty("users.name");
        String usersage= environment.getProperty("users.age");
        String discribe = environment.getProperty("users.discribe");
        System.out.println("users.name:"+usersname+" users.age:"+usersage+" discribe:"+discribe);
    }

}
