package com.example.myjavamavenapp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 新增用户请求DTO
 * 专门用于接收前端新增用户的入参，不暴露id、创建/更新时间等内部字段
 */
@Data // Lombok注解：自动生成getter/setter/toString
@NoArgsConstructor // Lombok注解：自动生成无参构造
public class CreateUserRequest {
    /**
     * 用户名：必填，长度2-20位
     */
    @NotBlank(message = "用户名不能为空")
    @Size(min = 2, max = 20, message = "用户名长度必须在2-20位之间")
    private String username;

    /**
     * 邮箱：必填，符合邮箱格式
     */
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 姓名：必填，长度2-20位
     */
    @NotBlank(message = "姓名不能为空")
    @Size(min = 2, max = 20, message = "姓名长度必须在2-20位之间")
    private String name;
}
