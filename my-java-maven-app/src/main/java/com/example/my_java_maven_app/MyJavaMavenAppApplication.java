package com.example.my_java_maven_app;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.my_java_maven_app.mapper") // 扫描Mapper接口包路径
public class MyJavaMavenAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(MyJavaMavenAppApplication.class, args);
    }

}
