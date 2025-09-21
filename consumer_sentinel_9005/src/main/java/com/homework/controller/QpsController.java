package com.homework.controller;

import com.alibaba.csp.sentinel.Entry;
import com.alibaba.csp.sentinel.SphO;
import com.alibaba.csp.sentinel.SphU;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.homework.config.CustomerBlockHandler;
import com.homework.config.Result;
import com.homework.service.WebGisService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
@RequestMapping("/qps")
public class QpsController {
    @Resource
    private WebGisService service;
    @GetMapping("entrance1")
    public String entrance1(){
        return service.testChain();
    }
    @GetMapping("entrance2")
    public String entrance2(){
        return service.testChain();
    }
    /*@GetMapping
    public String qps() throws BlockException {
        boolean b= SphO.entry("qps");
        if (b){
            try {
                return "qps";
            }finally {
                SphO.exit();
            }
        }else {
            return "被限流B";
        *//*}
        try (Entry entry= SphU.entry("qps")){
            return "qps";

        }catch (BlockException e){
            return "被限流";
        }*//*
        }
    }*/
    @SentinelResource(value = "qps",blockHandlerClass = CustomerBlockHandler.class,blockHandler = "handleException")
    @GetMapping
    public String qps(){
        return "qps";
    }
    @SentinelResource(value = "thread",blockHandlerClass = CustomerBlockHandler.class,blockHandler = "threadHandleException")
    @GetMapping("thread")
    public String threadLimit() throws InterruptedException {
        Thread.sleep(5000);
        return "threadLimit";
    }
    @GetMapping("ExceptionTest")
    public String exceptionTest(){
        return "自定义异常测试";
    }
    @GetMapping("test1")
    public String test1(){
        return "关联test1";
    }
    @GetMapping("test2")
    public String test2(){
        return "关联test2";
    }
    @GetMapping("slowRequest")
    public String slowRequest(){
        Random random = new Random();
        int r = random.nextInt(3000);
        try {
            Thread.sleep(r);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "慢请求";
    }
    @GetMapping("exceptionDemo")
    public String exceptionDemo(){
        int i = new Random().nextInt(2);
        if (i==0){
            throw new RuntimeException("异常测试");
        }
        return "异常测试";
    }
}
