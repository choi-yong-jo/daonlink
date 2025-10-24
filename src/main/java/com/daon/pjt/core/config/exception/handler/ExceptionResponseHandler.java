package com.daon.pjt.core.config.exception.handler;

import com.daon.pjt.biz.common.login.BizLoginLog;
import com.daon.pjt.core.config.exception.BadRequestException;
import com.daon.pjt.core.config.exception.LoginException;
import com.daon.pjt.core.config.exception.ValidationCheckException;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.common.login.dto.req.ReqLoginDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.text.MessageFormat;
import java.util.Arrays;

import static com.daon.pjt.core.config.api.handler.ApiResponse.response;
import static com.daon.pjt.core.config.message.utils.LocaleMessageUtils.getLocaleMessage;
import static com.daon.pjt.core.utils.StringUtils.isNull;
import static org.springframework.http.HttpStatus.*;

/**
 * Exception 발생시 특정 Exception 처리 응답 처리 진행 한다.
 */
@Slf4j
@Order(value = 0)
@RestControllerAdvice
@RequiredArgsConstructor
public class ExceptionResponseHandler extends ResponseEntityExceptionHandler {

    private final BizLoginLog cBizLoginLog;

    /**
     * BadRequestException api 응답 handler
     *
     * @param e
     * @param request
     * @return
     */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<Object> handleBadRequestException(BadRequestException e, WebRequest request) {
        String exceptionMsg = e.getMsg() == null ? e.getMessage() : e.getMsg();
        log.error("### BadRequestException {}", exceptionMsg);

        String sErrMsg = getLocaleMessage(e.getCode(), null, request.getLocale());
        if (isNull(sErrMsg)) {
            sErrMsg = exceptionMsg;
        }

        return response(BAD_REQUEST, e.getCode(), sErrMsg, null);
    }

    /**
     * ValidationCheckException api 응답 handler
     * 필수값 체크시 없는 경우 요청 한다.
     *
     * @param e
     * @param request
     * @return
     */
    @ExceptionHandler(ValidationCheckException.class)
    public ResponseEntity<Object> handleValidationCheckException(ValidationCheckException e, WebRequest request) {
        String exceptionMsg = e.getMsg() == null ? e.getMessage() : e.getMsg();
        log.error("### ValidationCheckException {}", exceptionMsg);

        String sErrMsg = getLocaleMessage(e.getCode(), null, request.getLocale());
        if (isNull(sErrMsg)) {
            sErrMsg = exceptionMsg;
        } else if (sErrMsg.contains("{0}")) {
            sErrMsg = MessageFormat.format(sErrMsg, exceptionMsg);
        }

        return response(BAD_REQUEST, e.getCode(), sErrMsg, null);
    }

    /**
     * LoginException api 응답 handler
     * 필수값 체크시 없는 경우 요청 한다.
     *
     * @param e
     * @param request
     * @return
     */
    @ExceptionHandler(LoginException.class)
    public ResponseEntity<Object> handleLoginException(LoginException e, WebRequest request) {
        String exceptionMsg = e.getMsg() == null ? e.getMessage() : e.getMsg();
        log.error("### LoginException {}", exceptionMsg);

        String sErrMsg = getLocaleMessage(e.getCode(), null, request.getLocale());
        if (isNull(sErrMsg)) {
            sErrMsg = exceptionMsg;
        }

        if (e.getData() != null) {
            try {
                ReqLoginDTO cReqLoginDTO = (ReqLoginDTO) e.getData();
                // 로그인 이력 관리 등록 처리
                cBizLoginLog.saveLoginLog(cReqLoginDTO.getLoginId(), e.getCode(), sErrMsg, cReqLoginDTO.getClientIp(), cReqLoginDTO.getUserAgent());
            } catch (Exception ex) {
                log.error("### LoginException : {}", ex.getMessage());
            }
        }

        return response(BAD_REQUEST, e.getCode(), sErrMsg, null);
    }

    /**
     * MethodArgumentNotValidException 응답 handler
     * - @Valid 에러 발생시 호출
     *
     * @param ex
     * @param headers
     * @param status
     * @param request
     * @return
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String errorMessage = ex.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        log.info("### MethodArgumentNotValidException{}", errorMessage);
        log.info("### MethodArgumentNotValidException{}", ex.getBindingResult());

        assert errorMessage != null;
        String[] arrErr = errorMessage.split(",");
        String[] arrErrMsg = Arrays.copyOfRange(arrErr, 1, arrErr.length);
        String sErrMsg = getLocaleMessage(arrErr[0], arrErrMsg, request.getLocale());

        return response(BAD_REQUEST, arrErr[0], sErrMsg, null);
    }

    /**
     * 404 에러 발생시 사용
     *
     * @param ex      the exception to handle
     * @param headers the headers to use for the response
     * @param status  the status code to use for the response
     * @param request the current request
     * @return
     */
    @Override
    protected ResponseEntity<Object> handleNoHandlerFoundException(NoHandlerFoundException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String sOperation = LogUtils.getOperation(this.getClass(), "handleNoHandlerFoundException");
        LogUtils.info(sOperation, "request", request);
        return response(NOT_FOUND, "404", ex.getLocalizedMessage(), null);
    }

    /**
     * 405 에러 발생시 사용
     *
     * @param ex      the exception to handle
     * @param headers the headers to use for the response
     * @param status  the status code to use for the response
     * @param request the current request
     * @return
     */
    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String sOperation = LogUtils.getOperation(this.getClass(), "handleHttpRequestMethodNotSupported");
        LogUtils.info(sOperation, "request", request);
        return response(METHOD_NOT_ALLOWED, "405", ex.getLocalizedMessage(), null);
    }

    /**
     *
     * @param ex      the exception to handle
     * @param headers the headers to use for the response
     * @param status  the status code to use for the response
     * @param request the current request
     * @return
     */
    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        String sOperation = LogUtils.getOperation(this.getClass(), "handleHttpMessageNotReadable");
        LogUtils.info(sOperation, "request", request);
        LogUtils.info(sOperation, "HttpMessageNotReadableException", ex);
        return response(BAD_REQUEST, "400", ex.getLocalizedMessage(), null);
    }

    /**
     * 500 Error (Internal Server Error)
     * 예상치 못한 모든 예외를 처리하는 핸들러
     *
     * @param ex      the exception to handle
     * @param request the current request
     * @return
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAllException(Exception ex, WebRequest request) {
        String sOperation = LogUtils.getOperation(this.getClass(), "Exception");
        LogUtils.error(sOperation, "request", request);
        LogUtils.error(sOperation, "Exception", ex);
        return response(INTERNAL_SERVER_ERROR, "500", ex.getLocalizedMessage(), null);
    }
}
