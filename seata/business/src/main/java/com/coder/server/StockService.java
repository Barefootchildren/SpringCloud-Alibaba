package com.coder.server;

import com.coder.entity.Stock;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(value = "seata-stock", path = "stock")
public interface StockService {
    @PutMapping("/{itemId}/{itemNum}")
     Stock reduceStock(@PathVariable Integer itemId, @PathVariable Integer itemNum);
}
