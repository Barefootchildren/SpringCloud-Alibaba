package com.homework.config;

import com.alibaba.csp.sentinel.slots.block.BlockException;

public class CustomerBlockHandler {
    public static String handleException(BlockException e) {
        return "限流了HandleException";
    }
    public static String threadHandleException(BlockException e) {
        return "线程限流了";
    }
}
