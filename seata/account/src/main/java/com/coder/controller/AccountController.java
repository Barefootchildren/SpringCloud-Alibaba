package com.coder.controller;

import com.coder.entity.Account;
import com.coder.server.AccountService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
public class AccountController {
    @Resource
    private AccountService accountService;
    @PutMapping("/{userId}/{num}")
    public Account reduceStock(@PathVariable Integer userId, @PathVariable Integer num){
        Account account = accountService.getById(userId);
        int balance = account.getBalance() - num;
        if(balance < 0){
            throw new RuntimeException("账户余额不足");
        }
        account.setBalance(balance);
        accountService.updateById(account);
        return account;
    }
}
