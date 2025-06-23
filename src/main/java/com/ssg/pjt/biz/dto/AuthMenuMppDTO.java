package com.ssg.pjt.biz.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * AUTH_MENU_MPP DTO
 * 권한-메뉴 매핑 정보 데이터 전송 객체
 */
@Data
public class AuthMenuMppDTO {

    // DB
    private String adminAuthMenuMppUuid; // 권한-메뉴 매핑 UUID
    private String adminAuthUuid;       // 권한 UUID
    private String menuUuid;            // 메뉴 UUID
    private String menuNm;              // 메뉴명
    private String menuDept;            // 메뉴 깊이
    private String viewYn;              // 조회 가능 여부 ("Y", "N")
    private String srchYn;              // 검색 가능 여부 ("Y", "N")
    private String saveYn;              // 저장 가능 여부 ("Y", "N")
    private String reqYn;               // 요청 가능 여부 ("Y", "N")
    private String apprYn;              // 승인 가능 여부 ("Y", "N")
    private String printYn;             // 출력 가능 여부 ("Y", "N")
    private String crtrUuid;            // 생성자 UUID
    private String crtnDttm;            // 생성 일시
    private String modrUuid;            // 수정자 UUID
    private String modiDttm;            // 수정 일시

    // ETC
    private String rn;
    private String id;

}