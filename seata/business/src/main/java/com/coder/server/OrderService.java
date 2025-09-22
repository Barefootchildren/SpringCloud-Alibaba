package com.coder.server;

import com.coder.entity.Itemorder;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(value = "seata-order", path = "order")
public interface OrderService {
    @PostMapping
     Itemorder reduceStock(@RequestBody Itemorder itemorder);
}
