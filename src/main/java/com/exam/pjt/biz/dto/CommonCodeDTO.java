package com.exam.pjt.biz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 공통코드 상세 Table DTO
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class CommonCodeDTO {

    private String initStatus; // 게시물 상태 코드 ( I : 등록, U : 수정, D:삭제 )
    private String commCdGrpId;	// 공통코드 그룹 ID
    private String commCdGrpCd;	// 공통코드 그룹 코드
    private String commCdId;		// 공통코드ID
    private String commCd;		// 공통코드
    private String commCdNm;	// 공통코드명
    private String commCdDesc;	// 공통코드설명
    private String etc1;		// 참조1
    private String etc2;		// 참조2
    private String etc3;		// 참조3
    private String etc4;		// 참조4
    private String etc5;		// 참조5
    private String etc6;		// 참조6
    private String etc7;		// 참조7
    private String etc8;		// 참조8
    private String etc9;		// 참조9
    private String etc10; 	// 참조10
    private String sortKey;	// 정렬순서
    private String useYn;	// 사용여부
    private String crtrId; // 생성자ID
    private String modrId; // 변경자ID
    private String adminId;	// 관리자ID

}
