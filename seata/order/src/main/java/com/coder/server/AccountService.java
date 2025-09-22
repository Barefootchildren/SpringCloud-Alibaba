package com.coder.server;

import com.coder.entity.Account;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

@FeignClient(value = "seata-account", path = "account")
public interface AccountService {
    @PutMapping("/{userId}/{money}")
     Account pay(@PathVariable Integer userId, @PathVariable Integer money);
}
