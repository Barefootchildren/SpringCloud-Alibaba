package com.coder.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coder.entity.Itemorder;
import com.coder.mapper.OrderMapper;
import com.coder.server.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Itemorder> implements OrderService {
}
