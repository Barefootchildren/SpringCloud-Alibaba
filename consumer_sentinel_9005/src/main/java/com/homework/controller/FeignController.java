package com.homework.controller;

import com.homework.service.FeignService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feign")
public class FeignController {
    @Resource
    private FeignService feignService;
    @GetMapping("{id}")
    public String getById(@PathVariable Integer id)
    {
        return feignService.getById(id);
    }
}
