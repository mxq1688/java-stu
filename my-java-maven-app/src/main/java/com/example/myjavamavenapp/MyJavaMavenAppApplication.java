package com.example.myjavamavenapp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.myjavamavenapp.mapper") // 扫描Mapper接口包路径
public class MyJavaMavenAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyJavaMavenAppApplication.class, args);
    }

}
