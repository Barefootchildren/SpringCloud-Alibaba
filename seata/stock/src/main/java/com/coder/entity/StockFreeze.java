package com.coder.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@TableName("stock_freeze")
@Accessors(chain = true)
public class StockFreeze {
    @TableId(type = IdType.INPUT)
    private String xid;
    private Integer itemId;
    private Integer freezeNum;
    private StockState state;
}
