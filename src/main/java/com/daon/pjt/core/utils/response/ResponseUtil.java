package com.daon.pjt.core.utils.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * ResponseEntity 응답 생성 유틸리티
 *
 * 예제 사용:
 * return ResponseUtil.ok(user);
 * return ResponseUtil.error(HttpStatus.BAD_REQUEST, "잘못된 요청입니다");
 */
public class ResponseUtil {

    // 성공 응답: HTTP 200 + body에 공통 응답 구조
    public static <T> ResponseEntity<CommonResponse<T>> ok(T data) {
        return ResponseEntity.ok(CommonResponse.success(data));
    }

    // 커스텀 에러 코드 및 메시지로 에러 응답
    public static <T> ResponseEntity<CommonResponse<T>> error(int code, String message) {
        return ResponseEntity.status(code).body(CommonResponse.error(code, message));
    }

    // HttpStatus 타입을 받아서 에러 응답 생성
    public static <T> ResponseEntity<CommonResponse<T>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(CommonResponse.error(status.value(), message));
    }
}