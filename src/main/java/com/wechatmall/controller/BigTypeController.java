package com.wechatmall.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wechatmall.entity.BigType;
import com.wechatmall.entity.Product;
import com.wechatmall.entity.R;
import com.wechatmall.entity.SmallType;
import com.wechatmall.service.IBigTypeService;
import com.wechatmall.service.IProductService;
import com.wechatmall.service.ISmallTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//商品大类Controller
@RestController
@RequestMapping("/bigType")
public class BigTypeController {
    @Autowired
    private IBigTypeService bigTypeService;
    @Autowired
    private ISmallTypeService smallTypeService;
    @Autowired
    private IProductService productService;

    //所有商品大类
    @GetMapping("/findAll")
    public R findAll(){
        List<BigType>bigTypeList=bigTypeService.list();
        Map<String,Object> map=new HashMap<>();
        map.put("message",bigTypeList);
        return R.ok(map);
    }

    @GetMapping("/findCategories")
    public R findCategories(){
        List<BigType>bigTypeList=bigTypeService.list();
        for(BigType bigType:bigTypeList){
             List<SmallType> smallTypeList=smallTypeService.list(new QueryWrapper<SmallType>().eq("bigTypeId",bigType.getId()));
            bigType.setSmallTypeList(smallTypeList);
            for(SmallType smallType:smallTypeList){
            List<Product>productList=productService.list(new QueryWrapper<Product>().eq("typeId", smallType.getId()));
            smallType.setProductList(productList);
             }
        }
        Map<String,Object> map=new HashMap<>();
        map.put("message",bigTypeList);
        return R.ok(map);
    }
}
