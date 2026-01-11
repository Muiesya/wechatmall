package com.wechatmall.constant;

public class SystemConstant {
    public static final int JWT_ERRCODE_NULL=4000;    //token不存在
    public static final int JWT_ERRCODE_EXPIRE=4001;//token过期
    public static final int JWT_ERRCODE_FAIL=4002;//验证不通过

    public static final String JWT_SECERT="XhafaTvV9I/OXM+RLQELME1PbkzGJpC5sjNXz+ZpNZ8=";//密钥
    public static final long JWT_TTL=60*60*1000;//token有效时间
}
