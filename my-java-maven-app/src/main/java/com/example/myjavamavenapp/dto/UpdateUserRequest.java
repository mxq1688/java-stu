package com.example.myjavamavenapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 更新用户请求DTO
 * 专门用于接收前端更新用户的入参，不暴露id、创建时间等不可修改字段
 * 更新时字段允许为空（仅更新传了的字段），但如果传值必须符合格式规则
 */
@Data // Lombok注解：自动生成getter/setter/toString
@NoArgsConstructor // Lombok注解：自动生成无参构造
public class UpdateUserRequest {
    /**
     * 用户名：非必填，传了的话长度必须在2-20位
     */
    @Size(min = 2, max = 20, message = "用户名长度必须在2-20位之间")
    private String username;

    /**
     * 邮箱：非必填，传了的话必须符合邮箱格式
     */
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 姓名：非必填，传了的话长度必须在2-20位
     */
    @Size(min = 2, max = 20, message = "姓名长度必须在2-20位之间")
    private String name;
}
