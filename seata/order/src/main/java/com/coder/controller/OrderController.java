package com.coder.controller;

import com.coder.entity.Itemorder;
import com.coder.server.AccountService;
import com.coder.server.OrderService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    private OrderService orderService;
    @Resource
    private AccountService accountService;
    @PostMapping
    public Itemorder reduceStock(@RequestBody Itemorder itemorder){
        int sum = itemorder.getNum() * itemorder.getPrice();
        accountService.pay(itemorder.getUserId(),sum);
        //int i=10/0;
        orderService.save(itemorder);
        return itemorder;
    }
}
