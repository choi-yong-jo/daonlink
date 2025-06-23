package com.ssg.pjt.biz.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ADMIN_AUTH_GRP_MST DTO
 * 권한 그룹 마스터 데이터 전송 객체
 */
@Data
public class AdminAuthGrpMstDTO {

    // DB
    private String adminAuthGrpUuid;    // 권한 그룹 UUID
    private String adminAuthGrpNm;      // 권한 그룹 이름
    private String adminAuthGrpDesc;    // 권한 그룹 설명
    private String delYn;               // 삭제 여부 ("Y", "N")
    private String crtrUuid;            // 생성자 UUID
    private String crtnDttm;            // 생성 일시
    private String modrUuid;            // 수정자 UUID
    private String modiDttm;            // 수정 일시

    // ETC
    private String rn;
    private String id;
    private String grpUserCnt;
    private String crtrNm;              // 최초작성자 명
    private String modrNm;              // 최종수정자 명
}