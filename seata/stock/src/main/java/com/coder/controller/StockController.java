package com.coder.controller;

import com.coder.entity.Stock;
import com.coder.server.StockService;
import com.coder.server.StockTCCService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/stock")
public class StockController {
    @Resource
    private StockService stockService;
    @Resource
    private StockTCCService stockTCCService;
    @PutMapping("/{itemId}/{itemNum}")
    public Stock reduceStock(@PathVariable Integer itemId, @PathVariable Integer itemNum){
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return stockTCCService.prepare(itemId, itemNum);
    }
/*    AT模式的分布式事务
    @PutMapping("/{itemId}/{itemNum}")
    public Stock reduceStock(@PathVariable Integer itemId, @PathVariable Integer itemNum){
        Stock stock = stockService.getById(itemId);
        int num = stock.getItemNum() - itemNum;
        if(num < 0){
            throw new RuntimeException("库存不足");
        }
        stock.setItemNum(num);
        stockService.updateById(stock);
        return stock;
    }*/
}
