package com.daon.pjt.core.config.exception;

import org.springframework.lang.Nullable;

/**
 * 로그인 처리 관련 Exception
 * 로그인 처리시 에러 로그 생성용
 */
public class LoginException extends CustomNestedRuntimeException {

    public LoginException(String code) {
        super(code, null, null, null);
    }
    public LoginException(String code, @Nullable String msg) {
        super(code, msg, null, null);
    }
    public LoginException(String code, @Nullable String msg, @Nullable Object data) {
        super(code, msg, data, null);
    }
    public LoginException(String code, @Nullable String msg, @Nullable Object data, @Nullable Throwable cThrowable) {
        super(code,msg,data,cThrowable);
    }
}
