package com.coder.server;

import com.baomidou.mybatisplus.extension.service.IService;
import com.coder.entity.Stock;
import com.coder.entity.StockFreeze;
import io.seata.rm.tcc.api.BusinessActionContext;
import io.seata.rm.tcc.api.BusinessActionContextParameter;
import io.seata.rm.tcc.api.LocalTCC;
import io.seata.rm.tcc.api.TwoPhaseBusinessAction;

@LocalTCC
public interface StockTCCService extends IService<StockFreeze> {
    @TwoPhaseBusinessAction(name="prepare", commitMethod = "confirm", rollbackMethod = "cancel")
    Stock prepare(@BusinessActionContextParameter(paramName = "itemId") Integer itemId,
                  @BusinessActionContextParameter(paramName = "num") Integer num);
    boolean confirm(BusinessActionContext context);
    boolean cancel(BusinessActionContext context);
}
