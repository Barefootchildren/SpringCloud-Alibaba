package com.coder.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

@Data
public class Itemorder {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private Integer userId;
    private Integer itemId;
    private Integer price;
    private Integer num;
}

