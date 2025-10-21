package com.daon.pjt.biz.common.commonCode.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizCommonCodeMstDTO extends CommonDTO implements Serializable {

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
    private int sortSeq;         // 정렬순서
    private String delYn;           // 삭제여부
    private String crtrUuid;        // 생성자고유ID
    private String crtrNm;        // 생성자
    private String crtnDttm;        // 생성일시
    private String modrUuid;        // 변경자고유ID
    private String modiDttm;        // 변경일시

}
