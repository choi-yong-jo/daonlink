package com.daon.pjt.core.config.exception;

import org.springframework.lang.Nullable;

/**
 * 값 체크 에러 Exception
 * 필수값 없을 경우 강제 발행 처리 함
 */
@SuppressWarnings("serial")
public class ValidationCheckException extends CustomNestedRuntimeException {

    public ValidationCheckException(String code) {
        super(code, null, null, null);
    }
    public ValidationCheckException(String code, @Nullable String msg) {
        super(code, msg, null, null);
    }
    public ValidationCheckException(String code, @Nullable String msg, @Nullable Object data) {
        super(code, msg, data, null);
    }
    public ValidationCheckException(String code, @Nullable String msg, @Nullable Object data, @Nullable Throwable cThrowable) {
        super(code,msg,data,cThrowable);
    }

}
