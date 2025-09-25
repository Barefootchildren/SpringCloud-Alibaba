package com.coder.server.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.coder.entity.Stock;
import com.coder.entity.StockFreeze;
import com.coder.entity.StockState;
import com.coder.mapper.StockFreezeMapper;
import com.coder.mapper.StockMapper;
import com.coder.server.StockTCCService;
import io.seata.core.context.RootContext;
import io.seata.rm.tcc.api.BusinessActionContext;
import io.seata.rm.tcc.api.BusinessActionContextParameter;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class StockTCCServiceImpl extends ServiceImpl<StockFreezeMapper, StockFreeze> implements StockTCCService {
    @Resource
    private StockMapper stockMapper;
    @Resource
    private StockFreezeMapper stockFreezeMapper;
    @Override
    public Stock prepare(Integer itemId, Integer num) {
        //获取全局事务xid
        String xid = RootContext.getXID();
        StockFreeze stockFreeze = stockFreezeMapper.selectById(xid);
        Stock stock = stockMapper.selectById(itemId);
        //防止业务悬挂
        if(stockFreeze!=null&&(stockFreeze.getState()== StockState.CONFIRM||stockFreeze.getState()== StockState.CANCEL)){
            return stock;
        }
        //先查询库存是否充足
        if(stock.getItemNum()<num){
            throw new UnsupportedOperationException("库存不足");
        }
        //在stock_freeze中记录冻结数量和状态
        StockFreeze freeze = new StockFreeze();
        freeze.setXid(xid).setState(StockState.TRY).setFreezeNum(num).setItemId(itemId);
        stockFreezeMapper.insert(freeze);
        //扣减stock库存数
        stock.setItemNum(stock.getItemNum()-num);
        stockMapper.updateById(stock);
        return stock;
    }

    @Override
    public boolean confirm(BusinessActionContext context) {
        String xid = context.getXid();
        int i = stockFreezeMapper.deleteById(xid);
        return i>0;
    }

    @Override
    public boolean cancel(BusinessActionContext context) {
        String xid = context.getXid();
        StockFreeze stockFreeze = stockFreezeMapper.selectById(xid);
        // 从 BusinessActionContext 中获取商品 id 和数量
        Integer itemId = (Integer) context.getActionContext("itemId");
        Integer num = (Integer) context.getActionContext("num");
        // 判断空回滚：如果 try 没有执行，先执行了 cancel
        if (stockFreeze == null) {
            stockFreezeMapper.insert(new StockFreeze().setXid(xid).setState(StockState.CANCEL).setFreezeNum(0).setItemId(itemId));
            return true;
        }
        // 判断幂等：如果已经是 CANCEL 状态，直接返回
        if (stockFreeze.getState() == StockState.CANCEL) {
            return true;
        }
        // 将冻结表中的数量重新放回库存表
        Stock stock = stockMapper.selectById(itemId);
        stock.setItemNum(stock.getItemNum() + num);
        stockMapper.updateById(stock);

        // 将冻结表数量清零并修改状态为 CANCEL
        stockFreeze.setFreezeNum(0);
        stockFreeze.setState(StockState.CANCEL);
        int i = stockFreezeMapper.updateById(stockFreeze);

        return i > 0;
    }
}