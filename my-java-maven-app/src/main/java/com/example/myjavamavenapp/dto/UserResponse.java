package com.example.myjavamavenapp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户响应DTO
 * 专门用于返回给前端的用户数据，只暴露需要的字段，避免泄露内部敏感信息
 */
@Data // Lombok注解：自动生成getter/setter/toString
@NoArgsConstructor // Lombok注解：自动生成无参构造
public class UserResponse {
    /**
     * 用户ID
     */
    private Long id;

    /**
     * 用户名
     */
    private String username;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 姓名
     */
    private String name;

    /**
     * 创建时间
     */
    private LocalDateTime createdAt;

    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
}
