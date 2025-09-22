package com.coder.controller;

import com.coder.entity.Itemorder;
import com.coder.server.OrderService;
import com.coder.server.StockService;
import io.seata.spring.annotation.GlobalTransactional;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/business")
public class BusinessController {
    @Resource
    private StockService stockService;
    @Resource
    private OrderService orderService;
    @PostMapping("/buy")
    @GlobalTransactional
    public String buy(@RequestBody Itemorder itemorder){
        stockService.reduceStock(itemorder.getItemId(),itemorder.getNum());
        orderService.reduceStock(itemorder);
        return "success";
    }
}
