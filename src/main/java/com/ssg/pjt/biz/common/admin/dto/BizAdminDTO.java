package com.ssg.pjt.biz.common.admin.dto;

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
public class BizAdminDTO extends CommonDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    private String adminUuid;               /* 관리자 UUID */
    private String adminLoginId;            /* 관리자 로그인 ID */
    private String adminPw;                 /* 관리자 비밀번호 */
    private String adminNm;                 /* 관리자 이름 */
    private String mobileNo;                /* 휴대전화 번호 */
    private String emailRegTypeCd;          /* 이메일 등록 유형 코드 */
    private String emailId;                 /* 이메일 아이디 */
    private String emailAddrCd;             /* 이메일 주소 코드 */
    private String fullEmailAddr;           /* 전체 이메일 주소 */
    private Boolean faAuthYn;               /* 2단계 인증 여부 */
    private String faAuthTypeCd;            /* 2단계 인증 유형 코드 */
    private LocalDateTime lastLoginDttm;    /* 마지막 로그인 일시 */
    private LocalDateTime lastPwModiDttm;   /* 마지막 비밀번호 변경 일시 */
    private LocalDateTime pwExprDttm;       /* 비밀번호 만료 일시 */
    private String adminStatCd;             /* 관리자 상태 코드 */
    private String adminAuthGrpUuid;        /* 관리자 권한 그룹 UUID */
    private String adminAuthUuid;           /* 관리자 권한 UUID */
    private Boolean delYn;                  /* 삭제 여부 */
    private String crtrUuid;                /* 생성자 UUID */
    private LocalDateTime crtnDttm;         /* 생성 일시 */
    private String modrUuid;                /* 수정자 UUID */
    private LocalDateTime modiDttm;         /* 수정 일시 */

}