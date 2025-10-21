package com.daon.pjt.platform.api.bo.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ResLoginDTO.java
 * 로그인 요청 응답 관련 DTO
 *
 * @author 김윤섭
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-29	김윤섭				최초 작성
 * </pre>
 * @since 2025-07-29
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonCodeGrpListDTO {

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpUuid;   // 공통코드그룹고유ID

    @Schema(description = "공통코드그룹ID", example = "")
    @JsonProperty(value = "commCdGrpId")
    private String commCdGrpId;     // 공통코드그룹ID

    @Schema(description = "공통코드그룹명", example = "")
    @JsonProperty(value = "commCdGrpNm")
    private String commCdGrpNm;     // 공통코드그룹명

    @Schema(description = "공통코드그룹설명", example = "")
    @JsonProperty(value = "commCdGrpDesc")
    private String commCdGrpDesc;   // 공통코드그룹설명

    private String delYn;

    private String crtrNm;
    
    private String crtrDttm;

}
