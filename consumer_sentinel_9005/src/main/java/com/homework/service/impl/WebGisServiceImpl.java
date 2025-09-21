package com.homework.service.impl;

import com.alibaba.csp.sentinel.adapter.spring.webmvc.callback.BlockExceptionHandler;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import com.homework.config.CustomerBlockHandler;
import com.homework.service.WebGisService;
import org.springframework.stereotype.Service;

@Service
public class WebGisServiceImpl implements WebGisService {
    @SentinelResource(value = "chian",blockHandler = "chainBlockHandler")
    @Override
    public String testChain() {
        return "链路访问测试";
    }
    public String chainBlockHandler(BlockException e){
        return "链路被限流";
    }
}
