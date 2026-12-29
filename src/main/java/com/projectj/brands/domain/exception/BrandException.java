package com.projectj.brands.domain.exception;

import lombok.Getter;

@Getter
public class BrandException extends RuntimeException {

    private final ErrorCode errorCode;

    public BrandException(ErrorCode errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public enum ErrorCode {
        BRAND_NOT_FOUND("Brand not found"),
        BRAND_ALREADY_EXISTS("Brand name already exists"),
        INVALID_BRAND_DATA("Invalid brand data");

        private final String defaultMessage;

        ErrorCode(String defaultMessage) {
            this.defaultMessage = defaultMessage;
        }

        public String getDefaultMessage() {
            return defaultMessage;
        }
    }

    public static BrandException notFound(String message) {
        return new BrandException(ErrorCode.BRAND_NOT_FOUND, message);
    }

    public static BrandException notFound() {
        return new BrandException(ErrorCode.BRAND_NOT_FOUND, ErrorCode.BRAND_NOT_FOUND.getDefaultMessage());
    }

    public static BrandException alreadyExists(String message) {
        return new BrandException(ErrorCode.BRAND_ALREADY_EXISTS, message);
    }

    public static BrandException alreadyExists() {
        return new BrandException(ErrorCode.BRAND_ALREADY_EXISTS, ErrorCode.BRAND_ALREADY_EXISTS.getDefaultMessage());
    }

    public static BrandException invalidData(String message) {
        return new BrandException(ErrorCode.INVALID_BRAND_DATA, message);
    }

    public static BrandException invalidData() {
        return new BrandException(ErrorCode.INVALID_BRAND_DATA, ErrorCode.INVALID_BRAND_DATA.getDefaultMessage());
    }
}
