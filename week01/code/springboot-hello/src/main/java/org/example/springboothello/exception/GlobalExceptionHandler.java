package org.example.springboothello.exception;

import org.example.springboothello.vo.ResultVO; // 必须有这行
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResultVO<Void> handleRuntimeException(RuntimeException e) {
        return ResultVO.error(500, "服务器内部错误：" + e.getMessage());
    }

    @ExceptionHandler(IllegalAccessException.class)
    public ResultVO<Void> handleIllegalAccessException(IllegalAccessException e) {
        return ResultVO.error(403, "非法访问：" + e.getMessage());
    }
}