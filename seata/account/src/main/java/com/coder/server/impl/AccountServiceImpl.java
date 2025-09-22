package com.coder.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coder.entity.Account;
import com.coder.mapper.AccountMapper;
import com.coder.server.AccountService;
import org.springframework.stereotype.Service;

@Service
public class AccountServiceImpl extends ServiceImpl<AccountMapper, Account> implements AccountService {
}
