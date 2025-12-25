package com.wechatmall.entity;


import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

//商品小类
@Data
@TableName("t_smallType")
public class SmallType implements Serializable {
    private Integer id;//名称

    private String name;//名字

    private String remark;//描述

    private Integer bigTypeId;//大类id

    @TableField(select = false)
    private BigType bigType;//所属商品大类

    @TableField(select = false)
    private List<Product> productList;//商品集合

}
