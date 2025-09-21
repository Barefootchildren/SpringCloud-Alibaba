package com.homework.controller;

import com.alibaba.cloud.sentinel.annotation.SentinelRestTemplate;
import com.alibaba.csp.sentinel.annotation.SentinelResource;
import com.alibaba.csp.sentinel.slots.block.BlockException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/param")
public class ParamController {
    @GetMapping("/{id}/{uid}")
    @SentinelResource(value = "getData",blockHandler = "blockHandlerParam")
    public String getData(@PathVariable Integer id,@PathVariable String uid){
        return "id:"+id+" uid:"+uid;
    }
    private String blockHandlerParam( Integer id, String uid, BlockException e){
        return "热点参数限流";
    }
}
