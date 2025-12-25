package com.wechatmall;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.wechatmall.mapper")
public class WechatmallV1Application {

	public static void main(String[] args) {
		SpringApplication.run(WechatmallV1Application.class, args);
	}

}
