package com.wechatmall.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("t_wxUserInfo")
public class WxUserInfo implements Serializable {
    private Integer id;//用户编号

    private String openId;//用户唯一标识

    private String nickName;//用户昵称

    private String avatarUrl;//用户头像的URL

    @JsonSerialize(using = CustomDateTimeSerializer.class)
    private Date RegisterDate;//注册日期

    @JsonSerialize(using = CustomDateTimeSerializer.class)
    private Date LastLoginDate;//最后登陆日期

    @TableField(select = false,exist = false)
    private String code;//微信用户传来的code
}
