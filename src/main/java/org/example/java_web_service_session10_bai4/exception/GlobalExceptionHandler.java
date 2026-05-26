package org.example.java_web_service_session10_bai4.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleBusiness(BusinessException ex) {

        log.warn("Lỗi nghiệp vụ: {}", ex.getMessage());

        Map<String, Object> response = new HashMap<>();

        response.put("timestamp", LocalDateTime.now());
        response.put("status", 400);
        response.put("errorCode", ex.getErrorCode());
        response.put("message", ex.getMessage());

        return response;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleValidation(MethodArgumentNotValidException ex) {

        log.warn("Lỗi validate");

        Map<String, Object> response = new HashMap<>();

        response.put("status", 400);

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {

            response.put(error.getField(), error.getDefaultMessage());
        }

        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleSystem(Exception ex) {

        log.error("Lỗi hệ thống", ex);

        Map<String, Object> response = new HashMap<>();

        response.put("status", 500);
        response.put("message", "Lỗi máy chủ");

        return response;
    }
}
