package com.exam.pjt.core.api.handler;

import com.exam.pjt.core.api.dto.ApiResult;
import com.exam.pjt.core.exception.AuthenticationException;
import com.exam.pjt.core.exception.BadRequestException;
import com.exam.pjt.core.exception.ValidationCheckException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Exception 발생시 특정 Exception 처리 응답 처리 진행 한다.
 */
@Slf4j
@Order(value = 0)
@ControllerAdvice
public class ExceptionResponseHandler extends ResponseEntityExceptionHandler {

    /**
    * BadRequestException api 응답 handler
    * @param e
    * @return
    */
    @ExceptionHandler( BadRequestException.class )
    public ResponseEntity<Object> handleBadRequestException( BadRequestException e )
    {
        log.error( "### BadRequestException" + e.getMsg() == null ? e.getMessage() : e.getMsg() );

        return new ResponseEntity<Object>(
                    new ApiResult().builder()
                    .httpStatus(HttpStatus.BAD_REQUEST.value())
                    .resultCode(e.getCode())
                    .resultMsg( e.getMsg())
                    .data(null)
                    .build()
                , new HttpHeaders(), HttpStatus.BAD_REQUEST );
    }

    /**
     * ValidationCheckException api 응답 handler
     * 필수값 체크시 없는 경우 요청 한다.
     * @param e
     * @return
     */
    @ExceptionHandler( ValidationCheckException.class )
    public ResponseEntity<Object> handleBadRequestException( ValidationCheckException e )
    {
        log.error( "### ValidationCheckException" + e.getMsg() == null ? e.getMessage() : e.getMsg() );

        return new ResponseEntity<Object>(
                new ApiResult().builder()
                .httpStatus( HttpStatus.BAD_REQUEST.value() )
                .resultCode( e.getCode() )
                .resultMsg( e.getMsg() )
                .data( null )
                .build()
                , new HttpHeaders(), HttpStatus.BAD_REQUEST );
    }

    /**
     * AuthenticationException api 응답 handler
     * JWT 인증 관련 Exception 발생시 요청한다.
     * @param e
     * @return
     */
    @ExceptionHandler( AuthenticationException.class )
    public ResponseEntity<Object> handleBadRequestException( AuthenticationException e )
    {
        log.error( "### AuthenticationException" + e.getMsg() == null ? e.getMessage() : e.getMsg() );

        return new ResponseEntity<Object>(
                new ApiResult().builder()
                        .httpStatus( HttpStatus.UNAUTHORIZED.value() )
                        .resultCode( e.getCode() )
                        .resultMsg( e.getMsg() )
                        .data( null )
                        .build()
                , new HttpHeaders(), HttpStatus.UNAUTHORIZED );
    }



}
