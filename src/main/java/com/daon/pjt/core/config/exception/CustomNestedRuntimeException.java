package com.daon.pjt.core.config.exception;

import lombok.Getter;
import org.springframework.core.NestedRuntimeException;
import org.springframework.lang.Nullable;

@Getter
@SuppressWarnings("serial")
abstract public class CustomNestedRuntimeException extends NestedRuntimeException {

    private final String code;
    @Nullable
    private final String msg;
    @Nullable
    private final Object data;

    public CustomNestedRuntimeException(String code) {
        this(code, null, null, null);
    }
    public CustomNestedRuntimeException(String code, @Nullable String msg) {
        this(code, msg, null, null);
    }
    public CustomNestedRuntimeException(String code, @Nullable String msg, @Nullable Object data) {
        this(code, msg, data, null);
    }
    public CustomNestedRuntimeException(String code, @Nullable String msg, @Nullable Object data, @Nullable Throwable cThrowable) {
        super(null, cThrowable);
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
}
