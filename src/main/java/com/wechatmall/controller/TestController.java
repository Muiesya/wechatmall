package com.wechatmall.controller;

import com.wechatmall.entity.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
//测试

@RestController
@RequestMapping("wechatmall")
public class TestController {
    @GetMapping("/test")
    public R test(){
        return R.ok("op666");
    }
}
