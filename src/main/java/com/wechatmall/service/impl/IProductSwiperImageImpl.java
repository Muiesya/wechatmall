package com.wechatmall.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wechatmall.entity.ProductSwiperImage;


import com.wechatmall.mapper.ProductSwiperImageMapper;
import com.wechatmall.service.IProductSwiperImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

//产品轮播图片service实现类

@Service("productSwiperImage")
public class IProductSwiperImageImpl extends ServiceImpl<ProductSwiperImageMapper, ProductSwiperImage> implements IProductSwiperImageService {

    @Autowired
    private ProductSwiperImageMapper productSwiperImagerMapper;
}
