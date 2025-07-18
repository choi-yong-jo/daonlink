package com.ssg.pjt.core.config.api.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ApiResult {

    /** Http 상태 코드 */
    private int httpStatus;
    /** 결과코드 */
    private String resultCode;
    /** 결과메시지 */
    private String resultMsg;
    /** 응답 데이터 */
    private Object data;

}
