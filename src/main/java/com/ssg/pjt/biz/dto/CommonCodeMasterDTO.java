package com.ssg.pjt.biz.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

/**
 * 공통 코드 마스터 (= 그룹 코드)
 * - 관련 공통 코드 포함
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommonCodeMasterDTO {
    private String commCdGrpUuid;   // 공통코드그룹고유ID
    private String commCdGrpId;     // 공통코드그룹ID
    private String commCdGrpNm;     // 공통코드그룹명
    private String commCdGrpDesc;   // 공통코드그룹설명
    private String ref01;           // 예비코드01
    private String ref02;           // 예비코드02
    private String ref03;           // 예비코드03
    private String ref04;           // 예비코드04
    private String ref05;           // 예비코드05
    private String ref06;           // 예비코드06
    private String ref07;           // 예비코드07
    private String ref08;           // 예비코드08
    private String ref09;           // 예비코드09
    private String ref10;           // 예비코드10
    private String sortSeq;         // 정렬순서
    private String delYn;           // 삭제여부
    private String crtrUuid;        // 생성자고유ID
    private String crtnDttm;        // 생성일시
    private String modrUuid;        // 변경자고유ID
    private String modiDttm;        // 변경일시
}
