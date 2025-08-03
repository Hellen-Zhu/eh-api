package com.api.ehapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan; // 1. 导入 @MapperScan

@SpringBootApplication
@MapperScan("com.api.ehapi.mapper")
public class EhApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(EhApiApplication.class, args);
    }

}
