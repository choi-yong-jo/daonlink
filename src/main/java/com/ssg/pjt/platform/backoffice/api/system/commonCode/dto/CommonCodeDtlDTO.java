package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.core.extend.dto.CommonDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonCodeDtlDTO extends CommonDTO implements Serializable {

    @Schema(description = "공통코드상세고유ID", example = "")
    @JsonProperty("commCdDtlUuid")
    private String commCdDtlUuid; // 공통코드상세고유ID

    @Schema(description = "공통코드그룹고유ID", example = "")
    private String commCdGrpUuid; // 공통코드그룹고유ID

    @Schema(description = "공통코드", example = "")
    private String commCd; // 공통코드

    @Schema(description = "공통코드명", example = "")
    private String commCdNm; // 공통코드명

    @Schema(description = "공통코드설명", example = "")
    private String commCdDesc; // 공통코드설명

    @Schema(description = "예비코드01", example = "")
    private String ref01; // 예비코드01

    @Schema(description = "예비코드02", example = "")
    private String ref02; // 예비코드02

    @Schema(description = "예비코드03", example = "")
    private String ref03; // 예비코드03

    @Schema(description = "예비코드04", example = "")
    private String ref04; // 예비코드04

    @Schema(description = "예비코드05", example = "")
    private String ref05; // 예비코드05

    @Schema(description = "예비코드06", example = "")
    private String ref06; // 예비코드06

    @Schema(description = "예비코드07", example = "")
    private String ref07; // 예비코드07

    @Schema(description = "예비코드08", example = "")
    private String ref08; // 예비코드08

    @Schema(description = "예비코드09", example = "")
    private String ref09; // 예비코드09

    @Schema(description = "예비코드10", example = "")
    private String ref10; // 예비코드10

    @Schema(description = "정렬순서", example = "")
    private int sortSeq; // 정렬순서

    @Schema(description = "삭제여부", example = "")
    private String delYn; // 삭제여부

    private String crtrUuid; // 생성자고유ID

    @Schema(description = "생성자명", example = "")
    private String crtrNm; // 생성자명

    @Schema(description = "생성일시", example = "")
    private String crtnDttm; // 생성일시

    private String modrUuid; // 변경자고유ID
    @Schema(description = "변경자명", example = "")

    private String modrNm; // 변경자명

    @Schema(description = "변경일시", example = "")
    private String modiDttm; // 변경일시
}
