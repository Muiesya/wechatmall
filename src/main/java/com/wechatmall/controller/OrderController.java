package com.wechatmall.controller;

import com.alibaba.fastjson2.util.DateUtils;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wechatmall.entity.Order;
import com.wechatmall.entity.OrderDetail;
import com.wechatmall.entity.R;
import com.wechatmall.service.IOrderDetailService;
import com.wechatmall.service.IOrderService;
import com.wechatmall.util.DateUtil;
import com.wechatmall.util.JwtUtils;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//
@RestController
@RequestMapping("/my/order")
public class OrderController {

    @Autowired
    private IOrderService orderService;
    @Autowired
    private IOrderDetailService orderDetailService;

    //创建订单，返回订单号
    @RequestMapping("create")
    @Transactional
    public R create(@RequestBody Order order, @RequestHeader(value = "token")String token){

        //通过token获取openid
        System.out.println("token:"+token);
        System.out.println("order:"+order);
        //添加订单到数据库
        Claims claims = JwtUtils.validateJWT(token).getClaims();
        if(claims!=null){
            System.out.println("openid:"+claims.getId());
            order.setUserId(claims.getId());
        }
        order.setOrderNo("JAVA"+ DateUtil.getCurrentDateStr());
        order.setCreateDate(new Date());

        OrderDetail[]goods=order.getGoods();
        orderService.save(order);
        //添加订单详情到数据库
        for( int i=0;i<goods.length;i++){
            OrderDetail orderDetail=goods[i];
            orderDetail.setMId(order.getId());
            orderDetailService.save(orderDetail);
        }
        Map<String,Object> resultMap=new HashMap<>();
        resultMap.put("orderNo",order.getOrderNo());
        return R.ok(resultMap);
    }

    //订单查询tap值 0全部订单 1待付款 2待收货 3退款退货
    @RequestMapping("/list")
    public R list(Integer type){
        System.out.println("type:"+type);

        List<Order> orderList=null;
        Map<String,Object> resultMap=new HashMap<>();
        if(type==0){
            orderList=orderService.list(new QueryWrapper<Order>().orderByAsc("id"));
        }else{
            orderList=orderService.list(new QueryWrapper<Order>().eq("status",type).orderByAsc("id"));

        }
        resultMap.put("orderList",orderList);
        return R.ok(resultMap);
    }
}
