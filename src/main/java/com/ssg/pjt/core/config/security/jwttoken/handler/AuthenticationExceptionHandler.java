package com.ssg.pjt.core.config.security.jwttoken.handler;

import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.api.handler.ApiResponse;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.SignatureException;
import io.jsonwebtoken.UnsupportedJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


/**
 * AuthenticationExceptionHandler.java
 * JWT 토큰 인증 오류 발생시 호출 하는 ExceptionHandler
 *
 * @author 김윤섭
 * @since 2025-07-18
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-18	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
@RestControllerAdvice
public class AuthenticationExceptionHandler {

    /**
     * 유효하지 않는 토큰 에러 발생시
     * @return
     */
    @ExceptionHandler(SignatureException.class)
    public ResponseEntity<Object> handleSignatureException() {
        return ApiResponse.response(HttpStatus.UNAUTHORIZED, ResultCode.E9001, "", null );
    }

    /**
     * 올바르지 않은 토큰 에러 발생시
     * @return
     */
    @ExceptionHandler(MalformedJwtException.class)
    public ResponseEntity<Object> handleMalformedJwtException() {
        return ApiResponse.response(HttpStatus.UNAUTHORIZED, ResultCode.E9001, "", null );
    }

    /**
     * 토큰 유효기간 만료 에러 발생시
     * @return
     */
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<Object> handleExpiredJwtException() {
        return ApiResponse.response(HttpStatus.UNAUTHORIZED, ResultCode.E9002, "", null );
    }
    /**
     * 지원 하지 않는 토큰 에러 발생시
     * @return
     */
    @ExceptionHandler(UnsupportedJwtException.class)
    public ResponseEntity<Object> handleUnsupportedJwtException() {
        return ApiResponse.response(HttpStatus.UNAUTHORIZED, ResultCode.E9003, "", null );
    }
    /**
     * jwt token payload 값 없는 경우 에러 발생시
     * @return
     */
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Object> handleIllegalArgumentException() {
        return ApiResponse.response(HttpStatus.UNAUTHORIZED, ResultCode.E9004, "", null );
    }

}
