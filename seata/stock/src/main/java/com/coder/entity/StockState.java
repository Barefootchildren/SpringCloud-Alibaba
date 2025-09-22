package com.coder.entity;

import com.baomidou.mybatisplus.annotation.EnumValue;

public enum StockState {
    TRY(0),
    CONFIRM(1),
    CANCEL(2);
    @EnumValue
    private final int state;
    StockState(int state) {
        this.state = state;
    }
}
