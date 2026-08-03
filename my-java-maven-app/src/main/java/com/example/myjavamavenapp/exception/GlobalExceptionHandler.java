package com.example.myjavamavenapp.exception;

import com.example.myjavamavenapp.common.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 全局异常处理器
 * 统一拦截所有Controller抛出的异常，返回标准化的错误响应，避免错误栈直接暴露给前端
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 处理参数校验异常（@Valid注解校验失败）
     * 400 Bad Request
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<List<String>>> handleValidationException(MethodArgumentNotValidException e) {
        List<String> errors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "参数错误")
                .collect(Collectors.toList());
        Result<List<String>> result = Result.error(400, "参数校验失败");
        result.setData(errors);
        return ResponseEntity.badRequest().body(result);
    }

    /**
     * 处理表单绑定异常
     * 400 Bad Request
     */
    @ExceptionHandler(BindException.class)
    public ResponseEntity<Result<List<String>>> handleBindException(BindException e) {
        List<String> errors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "参数错误")
                .collect(Collectors.toList());
        Result<List<String>> result = Result.error(400, "参数绑定失败");
        result.setData(errors);
        return ResponseEntity.badRequest().body(result);
    }

    /**
     * 处理参数类型不匹配异常（比如ID传了非数字）
     * 400 Bad Request
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Result<Void>> handleTypeMismatchException(MethodArgumentTypeMismatchException e) {
        String error = String.format("参数 %s 类型不正确", e.getName());
        return ResponseEntity.badRequest().body(Result.error(400, error));
    }

    /**
     * 处理自定义业务异常
     * 根据异常携带的状态码返回对应HTTP状态
     */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBusinessException(BusinessException e) {
        return ResponseEntity.status(e.getStatus()).body(Result.error(e.getCode(), e.getMessage()));
    }

    /**
     * 处理数据库唯一约束冲突异常（比如用户名/邮箱重复）
     * 409 Conflict
     */
    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<Result<Void>> handleDuplicateKeyException(DuplicateKeyException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Result.error(409, "数据已存在，请勿重复提交"));
    }

    /**
     * 处理其他未知异常
     * 500 Internal Server Error
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleException(Exception e) {
        // 生产环境不要把e.getMessage()返回给前端，避免泄露敏感信息，这里仅学习用
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.error(500, "服务器内部错误: " + e.getMessage()));
    }
}
