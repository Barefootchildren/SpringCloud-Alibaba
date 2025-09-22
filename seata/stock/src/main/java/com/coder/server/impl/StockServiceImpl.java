package com.coder.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coder.entity.Stock;
import com.coder.mapper.StockMapper;
import com.coder.server.StockService;
import org.springframework.stereotype.Service;

@Service
public class StockServiceImpl extends ServiceImpl<StockMapper, Stock> implements StockService {
}
