package com.ssg.pjt.biz.common.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
public class BizCommonCodeDtlDTO extends CommonDTO implements Serializable {
    private String commCdDtlUuid; // 공통코드상세고유ID
    private String commCdGrpUuid; // 공통코드그룹고유ID
    private String commCd; // 공통코드
    private String orgCommCd; // 이전공통코드
    private String commCdNm; // 공통코드명
    private String commCdDesc; // 공통코드설명
    private String ref01; // 예비코드01
    private String ref02; // 예비코드02
    private String ref03; // 예비코드03
    private String ref04; // 예비코드04
    private String ref05; // 예비코드05
    private String ref06; // 예비코드06
    private String ref07; // 예비코드07
    private String ref08; // 예비코드08
    private String ref09; // 예비코드09
    private String ref10; // 예비코드10
    private int sortSeq; // 정렬순서
    private String delYn; // 삭제여부
    private String crtrUuid; // 생성자고유ID
    private String crtrNm; // 생성자명
    private String crtnDttm; // 생성일시
    private String modrUuid; // 변경자고유ID
    private String modrNm; // 변경자명
    private String modiDttm; // 변경일시
}
