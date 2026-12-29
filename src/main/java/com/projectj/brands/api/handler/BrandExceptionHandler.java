package com.projectj.brands.api.handler;

import com.projectj.brands.domain.exception.BrandException;
import com.projectj.brands.shared.response.ErrorResponseDto;
import com.projectj.brands.shared.exception.BaseDomainExceptionHandler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice(basePackages = "com.projectj.brands")
public class BrandExceptionHandler extends BaseDomainExceptionHandler {

    @ExceptionHandler(BrandException.class)
    public ResponseEntity<ErrorResponseDto> handleBrandException(BrandException ex) {
        HttpStatus httpStatus = mapErrorCodeToHttpStatus(ex.getErrorCode());
        return buildErrorResponse(ex.getMessage(), httpStatus);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidationException(MethodArgumentNotValidException ex) {
        List<String> details = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .toList();
        return buildErrorResponse("Validation failed", details, HttpStatus.BAD_REQUEST);
    }

    private HttpStatus mapErrorCodeToHttpStatus(BrandException.ErrorCode errorCode) {
        return switch (errorCode) {
            case BRAND_NOT_FOUND -> HttpStatus.NOT_FOUND;
            case BRAND_ALREADY_EXISTS -> HttpStatus.CONFLICT;
            case INVALID_BRAND_DATA -> HttpStatus.BAD_REQUEST;
        };
    }
}
