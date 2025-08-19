package com.ssg.pjt.biz.common.admin.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ssg.pjt.biz.common.login.BizLogin;
import com.ssg.pjt.core.extend.dto.CommonDTO;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizAdminDTO extends CommonDTO implements Serializable {
    private String adminUuid;               /* 관리자 UUID */
    private String adminLoginId;            /* 관리자 로그인 ID */
    private String adminPw;                 /* 관리자 비밀번호 */
    private String adminNm;                 /* 관리자 이름 */
    private String mobileNum;                /* 휴대전화 번호 */
    private String emailRegTypCd;          /* 이메일 등록 유형 코드 */
    private String emailId;                 /* 이메일 아이디 */
    private String emailAddrCd;             /* 이메일 주소 코드 */
    private String fullEmailAddr;           /* 전체 이메일 주소 */
    private String faAuthYn;               /* 2단계 인증 여부 */
    private String faAuthTypCd;            /* 2단계 인증 유형 코드 */
    private String lastLoginDttm;    /* 마지막 로그인 일시 */
    private String pwChangeYn;        /* 비밀번호 변경 여부 */
    private String lastPwModiDttm;   /* 마지막 비밀번호 변경 일시 */
    private String pwExprDttm;       /* 비밀번호 만료 일시 */
    private String adminStatCd;             /* 관리자 상태 코드 */
    private String adminAuthGrpUuid;        /* 관리자 권한 그룹 UUID */
    private String adminAuthGrpNm;          /* 관리자 권한 그룹명 */
    private String adminAuthUuid;           /* 관리자 권한 UUID */
    private String adminAuthNm;           /* 관리자 권한명 */
    private String delYn;                  /* 삭제 여부 */
    private String crtrUuid;                /* 생성자 UUID */
    private String crtnDttm;         /* 생성 일시 */
    private String modrUuid;                /* 수정자 UUID */
    private String modiDttm;         /* 수정 일시 */

}