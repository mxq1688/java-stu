package com.example.myjavamavenapp.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.myjavamavenapp.common.Result;
import com.example.myjavamavenapp.dto.CreateUserRequest;
import com.example.myjavamavenapp.dto.UpdateUserRequest;
import com.example.myjavamavenapp.dto.UserResponse;
import com.example.myjavamavenapp.exception.BusinessException;
import com.example.myjavamavenapp.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理 RESTful API
 *
 * 标准 REST 端点：
 * GET    /api/users       获取用户列表（默认分页，支持条件过滤）
 * GET    /api/users/{id}  获取单个用户
 * POST   /api/users       创建新用户
 * PUT    /api/users/{id}  更新用户
 * DELETE /api/users/{id}  删除用户
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 分页查询用户列表，支持按用户名、邮箱模糊过滤
     * GET /api/users                          默认第1页，每页10条
     * GET /api/users?pageNum=2&pageSize=20    自定义分页参数
     * GET /api/users?username=zhang           按用户名模糊搜索（默认分页）
     * GET /api/users?email=@gmail.com         按邮箱模糊搜索（默认分页）
     */
    @GetMapping
    public ResponseEntity<Result<IPage<UserResponse>>> getUsers(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String username,
            @RequestParam(required = false) String email) {
        IPage<UserResponse> pageResult = userService.pageUsers(pageNum, pageSize, username, email);
        return ResponseEntity.ok(Result.success(pageResult));
    }

    /**
     * 根据ID获取单个用户
     * GET /api/users/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Result<UserResponse>> getUserById(@PathVariable Long id) {
        UserResponse user = userService.findById(id)
                .orElseThrow(() -> BusinessException.notFound("用户不存在，ID: " + id));
        return ResponseEntity.ok(Result.success(user));
    }

    /**
     * 创建新用户
     * POST /api/users
     * POST /api/users/invite/{inviteCode}
     * POST /api/users?sendWelcomeEmail=true
     * POST /api/users/invite/SUMMER2024?sendWelcomeEmail=true
     */
    @PostMapping({"", "/invite/{inviteCode}"})
    public ResponseEntity<Result<UserResponse>> createUser(
            @PathVariable(required = false) String inviteCode,
            @Valid @RequestBody CreateUserRequest request,
            @RequestParam(required = false, defaultValue = "false") boolean sendWelcomeEmail) {
        UserResponse createdUser = userService.create(request);
        // 实际项目中：
        // 1. 根据 inviteCode 验证邀请码并处理奖励
        // 2. 根据 sendWelcomeEmail 决定是否发送邮件
        return ResponseEntity.status(HttpStatus.CREATED).body(Result.success(createdUser));
    }

    /**
     * 更新用户
     * PUT /api/users/{id}
     * PUT /api/users/{id}?notify=true
     */
    @PutMapping("/{id}")
    public ResponseEntity<Result<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRequest request,
            @RequestParam(required = false, defaultValue = "true") boolean notify) {
        UserResponse updatedUser = userService.update(id, request)
                .orElseThrow(() -> BusinessException.notFound("用户不存在，ID: " + id));
        return ResponseEntity.ok(Result.success(updatedUser));
    }

    /**
     * 删除用户
     * DELETE /api/users/{id}
     * DELETE /api/users/{id}?archive=true
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Result<Void>> deleteUser(
            @PathVariable Long id,
            @RequestParam(required = false, defaultValue = "false") boolean archive) {
        if (!userService.delete(id)) {
            throw BusinessException.notFound("用户不存在，ID: " + id);
        }
        // 实际项目中如果 archive=true，可以归档用户而不是物理删除
        return ResponseEntity.ok(Result.success());
    }
}
