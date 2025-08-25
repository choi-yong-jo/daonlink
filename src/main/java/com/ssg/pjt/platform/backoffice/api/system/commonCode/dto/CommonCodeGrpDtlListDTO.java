package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * CommonCodeGrpDtlListDTO.java
 * 로그인 요청 응답 관련 DTO
 *
 * @author 김윤섭
 * @since 2025-07-29
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-29	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "공통코드그룹상세")
public class CommonCodeGrpDtlListDTO {

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpUuid;   // 공통코드그룹고유ID

    @Schema(description = "공통코드그룹상세고유ID", example = "")
    @JsonProperty(value = "commCdDtlUuid")
    private String commCdDtlUuid;   // 공통코드그룹상세고유ID

    @Schema(description = "공통코드", example = "")
    @JsonProperty(value = "commCd")
    private String commCd;     // 공통코드

    @Schema(description = "공통코드명", example = "")
    @JsonProperty(value = "commCdNm")
    private String commCdNm;     // 공통코드명

    @Schema(description = "정렬순서", example = "")
    @JsonProperty(value = "sortSeq")
    private int sortSeq;   // 정렬순서

    @Schema(description = "삭제여부", example = "")
    @JsonProperty(value = "delYn")
    private String delYn;   // 삭제여부

    @Schema(description = "생성자명", example = "")
    @JsonProperty(value = "crtrNm")
    private String crtrNm;   // 생성자명

    @Schema(description = "생성일시", example = "")
    @JsonProperty(value = "crtnDttm")
    private String crtnDttm;   // 생성일시

}
