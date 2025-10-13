package com.daon.pjt.core.config.exception;

import org.springframework.lang.Nullable;

@SuppressWarnings("serial")
public class BadRequestException extends CustomNestedRuntimeException {

    public BadRequestException(String code) {
        super(code, null, null, null);
    }
    public BadRequestException(String code, @Nullable String msg) {
        super(code, msg, null, null);
    }
    public BadRequestException(String code, @Nullable String msg, @Nullable Object data) {
        super(code, msg, data, null);
    }
    public BadRequestException(String code, @Nullable String msg, @Nullable Object data, @Nullable Throwable cThrowable) {
        super(code,msg,data,cThrowable);
    }

}
