package com.homework.service;

import com.homework.service.impl.FeignServiceFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
@FeignClient(value = "provider-service-nacos",path = "/geocode", fallback= FeignServiceFallback.class)
public interface FeignService {
    @GetMapping("{id}")
    String getById(@PathVariable Integer id);
}
