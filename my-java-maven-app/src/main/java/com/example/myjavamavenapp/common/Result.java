package com.example.myjavamavenapp.common;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 统一响应体
 * 所有接口返回都用这个格式包装，方便前端统一处理
 * @param <T> 响应数据类型
 */
@Data
@NoArgsConstructor
public class Result<T> {
    /**
     * 响应码：200=成功，其他=失败
     */
    private Integer code;

    /**
     * 响应消息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    /**
     * 成功响应（无数据）
     */
    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        return result;
    }

    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}
