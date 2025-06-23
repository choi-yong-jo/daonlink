package com.ssg.pjt.biz.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ADMIN_AUTH_GRP_DTL DTO
 * 권한 그룹 상세 데이터 전송 객체
 */
@Data
public class AdminAuthGrpDtlDTO {

    // DB
    private String adminAuthGrpUuid;   // 권한 그룹 UUID
    private String adminAuthUuid;      // 권한 UUID
    private String adminAuthDesc;      // 권한 설명
    private String adminAuthNm;        // 권한 이름
    private String delYn;              // 삭제 여부 ("Y", "N")
    private String crtrUuid;           // 생성자 UUID
    private String crtnDttm;           // 생성 일시
    private String modrUuid;           // 수정자 UUID
    private String modiDttm;           // 수정 일시

    // ETC
    private String rn;
    private String id;
    private int authUserCnt;

}