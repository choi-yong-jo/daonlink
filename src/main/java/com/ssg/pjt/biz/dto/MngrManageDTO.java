package com.ssg.pjt.biz.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor  // 기본 생성자 자동 생성
@AllArgsConstructor // 모든 필드를 매개변수로 하는 생성자 생성
public class MngrManageDTO {
    // ADMIN_MST 테이블 컬럼
    private String adminUuid;          // 관리자 UUID (Primary Key)
    private String adminLoginId;       // 관리자 로그인 ID
    private String adminPw;            // 관리자 비밀번호
    private String adminNm;            // 관리자 이름
    private String mobileNo;           // 휴대전화 번호
    private String emailRegTypeCd;     // 이메일 등록 유형 코드
    private String emailRegTypeCdNm;     // 이메일 등록 유형 코드명
    private String emailId;            // 이메일 아이디
    private String emailAddrCd;        // 이메일 주소 코드
    private String emailAddrCdNm;        // 이메일 주소 코드명
    private String fullEmailAddr;      // 전체 이메일 주소
    private String faAuthYn;          // 2단계 인증 여부
    private String faAuthTypeCd;       // 2단계 인증 유형 코드
    private LocalDateTime lastLoginDttm; // 마지막 로그인 일시
    private LocalDateTime lastPwModiDttm; // 마지막 비밀번호 변경 일시
    private LocalDateTime pwExprDttm;  // 비밀번호 만료 일시
    private String adminStatCd;        // 관리자 상태 코드
    private String adminStatCdNm;        // 관리자 상태 코드명
    private String adminAuthGrpUuid;   // 관리자 권한 그룹 UUID
    private String adminAuthUuid;      // 관리자 권한 UUID
    private String delYn;             // 삭제 여부
    private String crtrUuid;           // 생성자 UUID
    private LocalDateTime crtnDttm;    // 생성 일시
    private String modrUuid;           // 수정자 UUID
    private LocalDateTime modiDttm;    // 수정 일시
    private String empNo;        /* 임직원 번호[CUBEONE] */
    private String assignPartNm;        /* 소속부서명 */
    private String positionNm;        /* 직책 */

    // 검색 조건
    private String srchAdminNm;        // 관리자명 검색
    private String srchAdminLoginId;   // 로그인ID 검색
    private String srchAdminStatCd;    // 관리자 상태 검색
    private String srchMobileNo;       // 휴대폰번호 검색

    // 페이징
    private int page = 1;              // 현재 페이지
    private int rows = 15;             // 페이지당 행수
    private int offset;                // OFFSET 값
    private int limit;                 // LIMIT 값

    // 응답용
    private int totalCount;            // 전체 건수
    private int records;               // jqGrid 응답용 전체 건수
    private int totalPages;            // 전체 페이지수
    private int no;                    // 순번

    // 화면 표시용 추가 필드
    private String adminStatNm;        // 관리자 상태명
    private String lastLoginDateStr;   // 마지막 로그인 일시 문자열
    private String crtnDttmStr;        // 생성일시 문자열
    
    

    /**
     * 페이징 계산
     */
    public void calculatePaging() {
        this.offset = (this.page - 1) * this.rows;
        this.limit = this.rows;
        if (this.totalCount > 0) {
            this.totalPages = (int) Math.ceil((double) this.totalCount / this.rows);
        }
        this.records = this.totalCount;
    }

    /**
     * 관리자 UUID 생성 (신규 등록시)
     */
    public void generateAdminUuid() {
        if (this.adminUuid == null || this.adminUuid.isEmpty()) {
            this.adminUuid = "ADMIN_" + System.currentTimeMillis() + "_" +
                    String.format("%04d", (int)(Math.random() * 10000));
        }
    }

    /**
     * 기본값 설정
     */
    public void setDefaults(String currentUserUuid) {
        if (this.delYn == null) {
            this.delYn = "N";
        }
        if (this.faAuthYn == null) {
            this.faAuthYn = "N";
        }
        if (this.adminStatCd == null) {
            this.adminStatCd = "01";
        }

//        this.crtrUuid = currentUserUuid;
        if (this.adminStatCd == null) {
            this.adminStatCd = "01";
        }

        this.crtnDttm = LocalDateTime.now();
        this.modiDttm = LocalDateTime.now();
        this.lastPwModiDttm = LocalDateTime.now();
        // 비밀번호 만료일 설정 (90일 후)
        this.pwExprDttm = LocalDateTime.now().plusDays(90);
    }

    /**
     * 수정정보 업데이트
     */
    public void updateModifyInfo(String currentUserUuid) {
        this.modiDttm = LocalDateTime.now();
        this.modrUuid = currentUserUuid;
    }

    /**
     * 전체 이메일 주소 생성
     */
//    public void generateFullEmailAddr() {
//        if (this.emailId != null && !this.emailId.isEmpty() &&
//                this.emailAddrCd != null && !this.emailAddrCd.isEmpty()) {
//            if("999".equals(this.emailAddrCd)){
//                this.fullEmailAddr = this.emailId ;
//            }else{
//                this.fullEmailAddr = this.emailId + "@" + getEmailDomainByCode(this.emailAddrCd);
//            }
//        }
//    }

    /**
     * 이메일 도메인 코드에 따른 도메인 반환
     */
    private String getEmailDomainByCode(String emailAddrCd) {
        switch (emailAddrCd) {
            case "GMAIL": return "gmail.com";
            case "NAVER": return "naver.com";
            case "DAUM": return "daum.net";
            case "COMPANY": return "company.com";
            default: return "unknown.com";
        }
    }
}
