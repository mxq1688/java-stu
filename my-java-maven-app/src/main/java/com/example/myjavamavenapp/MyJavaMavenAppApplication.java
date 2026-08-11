package com.example.myjavamavenapp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Mapper接口所在包路径，MyBatis-Plus 会自动扫描并创建实现类
@MapperScan("com.example.myjavamavenapp.mapper")
// 标记为Spring Boot启动类，包含配置自动扫描、依赖自动装配等核心功能
@SpringBootApplication
public class MyJavaMavenAppApplication {

    // 程序入口，main方法是Java应用的标准入口点
    public static void main(String[] args) {
        // 启动Spring Boot应用，返回ConfigurableApplicationContext容器
        SpringApplication.run(MyJavaMavenAppApplication.class, args);
    }

}
