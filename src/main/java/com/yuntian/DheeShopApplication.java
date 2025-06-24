package com.yuntian;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.yuntian.mapper")
public class DheeShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(DheeShopApplication.class, args);
    }

}
