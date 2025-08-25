package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ResLoginDTO.java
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
@Schema(description = "공통코드그룹")
public class CommonCodeGrpDTO {

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpUuid;   // 공통코드그룹고유ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpId;     // 공통코드그룹ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpNm;     // 공통코드그룹명

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String commCdGrpDesc;   // 공통코드그룹설명

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref01;           // 예비코드01

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref02;           // 예비코드02

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref03;           // 예비코드03

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref04;           // 예비코드04

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref05;           // 예비코드05

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref06;           // 예비코드06

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref07;           // 예비코드07

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref08;           // 예비코드08

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref09;           // 예비코드09

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "commCdGrpUuid")
    private String ref10;           // 예비코드10

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "sortSeq")
    private int sortSeq;         // 정렬순서

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "delYn")
    private String delYn;           // 삭제여부

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "crtrUuid")
    private String crtrUuid;        // 생성자고유ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "crtnDttm")
    private String crtnDttm;        // 생성일시

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "modrUuid")
    private String modrUuid;        // 변경자고유ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty(value = "modiDttm")
    private String modiDttm;        // 변경일시
}
