package com.exam.pjt.biz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 공통코드 조회 조건 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SrchCommonCodeDTO {

    private String srchCommCdGrpCd;	// 공통코드그룹코드
    private String srchCommCdGrpNm;	// 공통코드그룹코드명
    private String srchCommCdId;		// 공통코드ID
    private String srchCommCd;		// 공통코드
    private String srchCommCdNm;	// 공통코드명
    private String srchUseYn;	// 사용여부

}
