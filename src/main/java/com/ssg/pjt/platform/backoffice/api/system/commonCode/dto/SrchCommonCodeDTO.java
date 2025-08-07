package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * SrchCommCdDTO.java
 * 공통코드 조회 요청 DTO
 *
 * @author 김윤섭
 * @since 2025-07-31
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-31	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SrchCommonCodeDTO {

    @JsonProperty(value = "srchCommCdGrpId")
    @Schema(description = "공통코드그룹ID", example = "TEST_TYP_CD")
    private String srchCommCdGrpId;	/* 공통코드그룹ID */

    @JsonProperty(value = "srchCommCdGrpNm")
    @Schema(description = "공통코드그룹ID명", example = "테스트")
    private String srchCommCdGrpNm;	/* 공통코드그룹ID명 */

    @JsonProperty(value = "srchCommCdNm")
    @Schema(description = "공통코드명", example = "테스트")
    private String srchCommCdNm; /* 공통코드명 */

    private String srchCommCdGrpUuid; /* 공통코드그룹고유id */

}
