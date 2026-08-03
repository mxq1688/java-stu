package com.example.myjavamavenapp.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 用户实体类
 * 仅用于和数据库表做映射，不暴露给前端
 */
@Data // Lombok注解：自动生成getter/setter/toString/equals/hashCode
@NoArgsConstructor // Lombok注解：自动生成无参构造方法
@TableName("`user`") // MyBatis-Plus注解：指定对应数据库表名，加反引号避免user关键字冲突
public class User {
    /**
     * 用户ID，主键自增
     */
    @TableId(type = IdType.AUTO) // MyBatis-Plus注解：指定主键，自增策略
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

    /**
     * 快速构造方法（用于业务创建用户）
     */
    public User(String username, String email, String name) {
        this.username = username;
        this.email = email;
        this.name = name;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
}
