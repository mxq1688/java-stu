package com.example.myjavamavenapp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户响应 DTO（Data Transfer Object，数据传输对象）
 *
 * 作用：专门用于 Controller 层向前端返回用户数据。
 * 只暴露前端需要的字段，不包含 password（密码）等敏感信息，避免泄露。
 */
@Data // Lombok 组合注解：自动为所有字段生成 getter/setter，以及 toString()、equals()、hashCode() 方法，省去手写这些样板代码
@NoArgsConstructor // Lombok 注解：自动生成无参构造方法。MyBatis、Jackson(JSON序列化) 等框架需要类有无参构造才能正常实例化对象
public class UserResponse {

    /**
     * 用户ID（主键）
     * 对应数据库中的 id 字段，唯一标识一个用户
     */
    private Long id;

    /**
     * 用户名（登录账号）
     * 用户登录时使用的唯一名称
     */
    private String username;

    /**
     * 邮箱地址
     * 用于用户联系、找回密码等场景
     */
    private String email;

    /**
     * 真实姓名/昵称
     * 用于前端展示的用户名称
     */
    private String name;

    /**
     * 记录创建时间
     * 用户注册或数据插入时自动生成
     */
    private LocalDateTime createdAt;

    /**
     * 记录最后更新时间
     * 每次修改用户信息时自动更新
     */
    private LocalDateTime updatedAt;
}
