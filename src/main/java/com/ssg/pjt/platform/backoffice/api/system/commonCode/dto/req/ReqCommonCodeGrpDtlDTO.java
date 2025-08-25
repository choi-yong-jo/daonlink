package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

/**
 * SrchCommonDtlDTO.java
 * 공통코드 마스터 조회 요청 DTO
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
public class ReqCommonCodeGrpDtlDTO implements Serializable {
    @NotBlank(message = "E9100,공통코드그룹고유ID")
    @JsonProperty(value = "srchCommCdGrpUuid")
    @Schema(description = "공통코드그룹고유ID", example = "TEST_TYP_CD")
    private String srchCommCdGrpUuid;	/* 공통코드그룹고유ID */

    @NotBlank(message = "E9100,공통코드상세고유ID")
    @JsonProperty(value = "srchCommCdDtlUuid")
    @Schema(description = "공통코드상세고유ID", example = "01")
    private String srchCommCdDtlUuid;	/* 공통코드상세고유ID */
}
