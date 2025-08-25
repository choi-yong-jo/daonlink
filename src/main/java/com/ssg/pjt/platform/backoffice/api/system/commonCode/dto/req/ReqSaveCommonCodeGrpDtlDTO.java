package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

/**
 * ReqCommonCodeDtlDTO.java
 * 등록/수정시 사용하는 공통코드상세 DTO
 *
 * @author 김윤섭
 * @since 2025-08-11
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-11	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveCommonCodeGrpDtlDTO implements Serializable {

    @Schema(description = "공통코드상세고유ID", example = "")
    @JsonProperty( value = "commCdDtlUuid")
    private String commCdDtlUuid; // 공통코드상세고유ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty( value = "commCdGrpUuid")
    private String commCdGrpUuid; // 공통코드그룹고유ID

    @Schema(description = "공통코드", example = "")
    @JsonProperty( value = "commCd")
    private String commCd; // 공통코드

    @Schema(description = "이전공통코드", example = "")
    @JsonProperty( value = "orgCommCd")
    private String orgCommCd; // 이전공통코드

    @Schema(description = "공통코드명", example = "")
    @JsonProperty( value = "commCdNm")
    private String commCdNm; // 공통코드명

    @Schema(description = "공통코드설명", example = "")
    @JsonProperty( value = "commCdDesc")
    private String commCdDesc; // 공통코드설명

    @Schema(description = "예비코드01", example = "")
    @JsonProperty( value = "ref01")
    private String ref01; // 예비코드01

    @Schema(description = "예비코드02", example = "")
    @JsonProperty( value = "ref02")
    private String ref02; // 예비코드02

    @Schema(description = "예비코드03", example = "")
    @JsonProperty( value = "ref03")
    private String ref03; // 예비코드03

    @Schema(description = "예비코드04", example = "")
    @JsonProperty( value = "ref04")
    private String ref04; // 예비코드04

    @Schema(description = "예비코드05", example = "")
    @JsonProperty( value = "ref05")
    private String ref05; // 예비코드05

    @Schema(description = "예비코드06", example = "")
    @JsonProperty( value = "ref06")
    private String ref06; // 예비코드06

    @Schema(description = "예비코드07", example = "")
    @JsonProperty( value = "ref07")
    private String ref07; // 예비코드07

    @Schema(description = "예비코드08", example = "")
    @JsonProperty( value = "ref08")
    private String ref08; // 예비코드08

    @Schema(description = "예비코드09", example = "")
    @JsonProperty( value = "ref09")
    private String ref09; // 예비코드09

    @Schema(description = "예비코드10", example = "")
    @JsonProperty( value = "ref10")
    private String ref10; // 예비코드10

    @Schema(description = "정렬순서", example = "")
    @JsonProperty( value = "sortSeq")
    private String sortSeq; // 정렬순서
}
