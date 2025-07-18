package com.ssg.pjt.core.config.exception;

@SuppressWarnings("serial")
public class BizServiceException extends Exception {

    public BizServiceException() {
        super();
    }

    public BizServiceException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }

    public BizServiceException(String message, Throwable cause) {
        super(message, cause);
    }

    public BizServiceException(String message) {
        super(message);
    }

    public BizServiceException(Throwable cause) {
        super(cause);
    }






}
