package com.example.myjavamavenapp.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * 自定义业务异常
 * 用于抛出业务逻辑错误，由全局异常处理器统一捕获返回
 */
@Getter // Lombok注解：自动生成status和code字段的getter方法
public class BusinessException extends RuntimeException {
    /**
     * HTTP状态码
     */
    private final HttpStatus status;

    /**
     * 业务错误码
     */
    private final Integer code;

    public BusinessException(String message) {
        // 默认400错误，业务异常
        super(message);
        this.status = HttpStatus.BAD_REQUEST;
        this.code = 400;
    }

    public BusinessException(HttpStatus status, Integer code, String message) {
        super(message);
        this.status = status;
        this.code = code;
    }

    /**
     * 快速构造404资源不存在异常
     */
    public static BusinessException notFound(String message) {
        return new BusinessException(HttpStatus.NOT_FOUND, 404, message);
    }

    /**
     * 快速构造409冲突异常（如唯一约束冲突）
     */
    public static BusinessException conflict(String message) {
        return new BusinessException(HttpStatus.CONFLICT, 409, message);
    }
}
