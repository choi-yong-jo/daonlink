package com.daon.pjt.core.config.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ApiResult.java
 * [공통] API 응답 결과 DTO
 *
 *
 * @author 김윤섭
 * @since 2025-07-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-16	김윤섭				최초 작성
 *   2025-07-22	김윤섭				@JsonProperty 설정 추가
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiResult {

    /** Http 상태 코드 */
    @Schema(description = "Http 상태 코드", example = "200")
    @JsonProperty( value = "httpStatus")
    private int httpStatus;

    /** 결과코드 */
    @Schema(description = "결과코드", example = "S0000")
    @JsonProperty( value = "resultCode")
    private String resultCode;

    /** 결과메시지 */
    @Schema(description = "결과메시지", example = "정상처리되었습니다.")
    @JsonProperty( value = "resultMsg")
    private String resultMsg;

    /** 응답 데이터 */
    @Schema(description = "응답 데이터", example = "{}")
    @JsonProperty( value = "resultData")
    private Object data;

}
