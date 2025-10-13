package com.daon.pjt.core.config.exception;

import org.springframework.lang.Nullable;

/**
 * JWT 인증 관련 Exception 처리
 * Exception Handler 처리용
 */

public class AuthenticationException extends CustomNestedRuntimeException {
    public AuthenticationException(String code) {
        super(code, null, null, null);
    }

    public AuthenticationException(String code, @Nullable String msg) {
        super(code, msg, null, null);
    }

    public AuthenticationException(String code, @Nullable String msg, @Nullable Object data) {
        super(code, msg, data, null);
    }

    public AuthenticationException(String code, @Nullable String msg, @Nullable Object data, @Nullable Throwable cThrowable) {
        super(code, msg, data, cThrowable);
    }
}