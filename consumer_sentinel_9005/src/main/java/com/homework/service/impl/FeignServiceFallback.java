package com.homework.service.impl;

import com.homework.service.FeignService;
import org.springframework.stereotype.Component;

@Component
public class FeignServiceFallback implements FeignService {
    @Override
    public String getById(Integer id) {
        return "远程访问出现问题，被降级处理";
    }
}
