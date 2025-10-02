package com.daon.pjt.core.utils.response;

/**
 * API 응답을 위한 공통 Response DTO
 * @param <T> 실제 응답 데이터 타입
 *
 * 예제:
 * 성공 응답:
 * {
 *   "code": 200,
 *   "message": "요청 성공",
 *   "resultData": { "id": 1, "name": "홍길동" }
 * }
 *
 * 에러 응답:
 * {
 *   "code": 400,
 *   "message": "잘못된 요청입니다",
 *   "resultData": null
 * }
 */
public class CommonResponse<T> {
    private int resultCode;         // 상태 코드 (예: 200, 400, 500)
    private String resultMessage;   // 응답 메시지
    private T resultData;           // 실제 데이터

    public CommonResponse(int resultCode, String resultMessage, T resultData) {
        this.resultCode = resultCode;
        this.resultMessage = resultMessage;
        this.resultData = resultData;
    }

    // 성공 응답 생성용
    public static <T> CommonResponse<T> success(T resultData) {
        return new CommonResponse<>(200, "요청 성공", resultData);
    }

    // 에러 응답 생성용
    public static <T> CommonResponse<T> error(int code, String message) {
        return new CommonResponse<>(code, message, null);
    }

    // Getter/Setter 생략 가능 (Lombok 사용 시 @Getter, @Setter 사용)
    public int getResultCode() { return resultCode; }
    public String getResultMessage() { return resultMessage; }
    public T getResultData() { return resultData; }
}
