package com.ssg.pjt.biz.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * 관리자 권한 매핑을 위한 데이터 전송 객체 (DTO).
 *
 * 이 클래스는 관리자 권한에 관련된 정보를 나타냅니다.
 * 여기에는 식별 정보, 그룹 연관, 사용 상태, 그리고 레코드 생성 및 업데이트를 위한 메타데이터가 포함됩니다.
 * Lombok 애노테이션을 사용하여 getter, setter, 생성자 등의 보일러플레이트 코드를 자동 생성합니다.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class AdminAuthMprDTO {
    private String adminId;         // 관리자ID
    private String adminAuthGrpSeq; // 관리자권한그룹순번
    private String adminAuthCd;     // 관리자권한코드
    private String useYn;           // 사용여부
    private String instId;          // 등록자
    private LocalDateTime instDttm; // 등록일시
    private String updtId;          // 수정자
    private LocalDateTime updtDttm; // 수정일시
}
