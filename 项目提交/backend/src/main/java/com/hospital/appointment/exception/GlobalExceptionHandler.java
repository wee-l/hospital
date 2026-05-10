package com.hospital.appointment.exception;

import com.hospital.appointment.common.ApiResponse;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ApiResponse<?> handleBusiness(BusinessException ex, HttpServletResponse resp) {
        resp.setStatus(HttpStatus.BAD_REQUEST.value());
        return ApiResponse.error(ex.getCode(), ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> handleValid(MethodArgumentNotValidException ex, HttpServletResponse resp) {
        resp.setStatus(HttpStatus.BAD_REQUEST.value());
        String msg = ex.getBindingResult().getFieldError() != null
                ? ex.getBindingResult().getFieldError().getDefaultMessage()
                : "参数错误";
        return ApiResponse.error(400, msg);
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<?> handleAll(Exception ex, HttpServletResponse resp) {
        log.error("Unhandled exception", ex);
        resp.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
        return ApiResponse.error(500, "服务器内部错误：" + ex.getMessage());
    }
}
