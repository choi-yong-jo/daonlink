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
public class CommonCodeGrpDTO {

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

    @Schema(description = "예비코드01", example = "")
    @JsonProperty(value = "ref01")
    private String ref01;           // 예비코드01

    @Schema(description = "예비코드02", example = "")
    @JsonProperty(value = "ref02")
    private String ref02;           // 예비코드02

    @Schema(description = "예비코드03", example = "")
    @JsonProperty(value = "ref03")
    private String ref03;           // 예비코드03

    @Schema(description = "예비코드04", example = "")
    @JsonProperty(value = "ref04")
    private String ref04;           // 예비코드04

    @Schema(description = "예비코드05", example = "")
    @JsonProperty(value = "ref05")
    private String ref05;           // 예비코드05

    @Schema(description = "예비코드06", example = "")
    @JsonProperty(value = "ref06")
    private String ref06;           // 예비코드06

    @Schema(description = "예비코드07", example = "")
    @JsonProperty(value = "ref07")
    private String ref07;           // 예비코드07

    @Schema(description = "예비코드08", example = "")
    @JsonProperty(value = "ref08")
    private String ref08;           // 예비코드08

    @Schema(description = "예비코드09", example = "")
    @JsonProperty(value = "ref09")
    private String ref09;           // 예비코드09

    @Schema(description = "예비코드10", example = "")
    @JsonProperty(value = "ref10")
    private String ref10;           // 예비코드10

    @Schema(description = "정렬순서", example = "")
    @JsonProperty(value = "sortSeq")
    private int sortSeq;         // 정렬순서

    @Schema(description = "삭제여부", example = "")
    @JsonProperty(value = "delYn")
    private String delYn;           // 삭제여부

    @Schema(description = "생성자고유ID", example = "")
    @JsonProperty(value = "crtrUuid")
    private String crtrUuid;        // 생성자고유ID

    @Schema(description = "생성일시", example = "")
    @JsonProperty(value = "crtnDttm")
    private String crtnDttm;        // 생성일시

    @Schema(description = "변경자고유ID", example = "")
    @JsonProperty(value = "modrUuid")
    private String modrUuid;        // 변경자고유ID

    @Schema(description = "변경일시", example = "")
    @JsonProperty(value = "modiDttm")
    private String modiDttm;        // 변경일시
}
