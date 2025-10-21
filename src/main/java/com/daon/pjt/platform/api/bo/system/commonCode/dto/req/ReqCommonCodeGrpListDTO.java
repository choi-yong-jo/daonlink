package com.daon.pjt.platform.api.bo.system.commonCode.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ReqCommonCodeGrpListDTO.java
 * 공통코드 조회 요청 DTO
 *
 * @author 김윤섭
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-31	김윤섭				최초 작성
 * </pre>
 * @since 2025-07-31
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqCommonCodeGrpListDTO {

    @JsonProperty(value = "srchCommCdGrpId")
    @Schema(description = "공통코드그룹ID", example = "TEST_TYP_CD")
    private String srchCommCdGrpId;    /* 공통코드그룹ID */

    @JsonProperty(value = "srchCommCdGrpNm")
    @Schema(description = "공통코드그룹ID명", example = "테스트")
    private String srchCommCdGrpNm;    /* 공통코드그룹ID명 */

    @JsonProperty(value = "srchCommCdNm")
    @Schema(description = "공통코드명", example = "테스트")
    private String srchCommCdNm; /* 공통코드명 */

    @JsonProperty(value = "srchCommCdGrpUuid")
    @Schema(description = "공통코드그룹고유ID", example = "4522a6f1-88f1-4t2a-959f-63de4950b099")
    private String srchCommCdGrpUuid; /* 공통코드그룹고유id */

    @JsonProperty(value = "srchCommCdDtlUuid")
    @Schema(description = "공통코드상세고유ID", example = "4522a6f1-88f1-4t2a-959f-63de4950b099")
    private String srchCommCdDtlUuid; /* 공통코드상세고유id */

    @JsonProperty(value = "srchCommCd")
    @Schema(description = "공통코드", example = "01")
    private String srchCommCd;  /*공통코드*/

    @JsonProperty(value = "srchDelYn")
    @Schema(description = "삭제여부", example = "Y")
    private String srchDelYn;

}
