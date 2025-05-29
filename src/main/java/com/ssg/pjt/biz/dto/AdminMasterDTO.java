package com.ssg.pjt.biz.dto;

import lombok.*;
import java.time.LocalDateTime;

/**
 * 관리자 마스터 엔터티를 나타내는 DTO 클래스.
 *
 * 이 클래스는 관리자 사용자 정보(ID, 자격증명, 개인 정보, 상태, 생성 및 수정 관련 메타데이터 등)를 관리하기 위한 세부 사항을 포함하고 있습니다.
 * 필드는 Lombok 애노테이션을 사용하여 getter, setter, 생성자와 같은 보일러플레이트 코드를 자동 생성합니다.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class AdminMasterDTO {
    private String adminId;         // 관리자ID
    private String adminPasswd;     // 관리자비밀번호 (큐브원 암호화 필요)
    private String adminNm;         // 관리자명
    private String adminTypCd;      // 관리자구분코드
    private String adminStatCd;     // 관리자상태코드
    private String corpCd;          // 가맹점코드
    private String partNm;          // 파트명
    private String phoneNo;         // 핸드폰번호
    private String email;           // 이메일주소
    private String empNo;           // 임직원번호
    private String useYn;           // 사용여부
    private String instId;          // 등록자
    private LocalDateTime instDttm; // 등록일시
    private String updtId;          // 수정자
    private LocalDateTime updtDttm; // 수정일시
}
