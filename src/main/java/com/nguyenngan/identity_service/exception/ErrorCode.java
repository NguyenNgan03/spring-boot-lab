package com.nguyenngan.identity_service.exception;

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTON(9999, "Uncategorized Exception"),
    USER_EXISTED(1002, "User existed" ),
    USERNAME_INVALID(1003, "Username must at least 3 characters"),
    PASSWORD_INVALID(1004, "Password must at least 8 characters"),
    INVALID_KEY(1001, "Invalid Message Key"),
    ;

    private int code;
    private String message;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
