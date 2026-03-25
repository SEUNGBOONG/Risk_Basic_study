package com.example.risk.common.exception;

import com.example.risk.common.response.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // 🔥 커스텀 예외
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ErrorResponse> handleCustomException(CustomException e) {

        ErrorCode code = e.getErrorCode();

        return ResponseEntity
                .status(code.getStatus())
                .body(new ErrorResponse(code.getMessage()));
    }

    // 🔥 validation 에러
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException() {

        return ResponseEntity
                .badRequest()
                .body(new ErrorResponse("입력값이 올바르지 않습니다."));
    }

    // 🔥 기타 예외
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException() {

        return ResponseEntity
                .internalServerError()
                .body(new ErrorResponse("서버 오류 발생"));
    }
}