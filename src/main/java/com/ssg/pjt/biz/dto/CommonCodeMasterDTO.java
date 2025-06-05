package com.ssg.pjt.biz.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * CommonCodeMasterDTO는 공통 코드 마스터 테이블을 나타내는 데이터 전송 객체(Data Transfer Object)입니다.
 *
 * 이 클래스는 공통 코드 마스터 레코드와 관련된 정보를 처리하는 데 사용되며,
 * 식별자, 설명, 사용 여부, 생성 및 업데이트와 관련된 메타데이터를 포함하고 있습니다.
 * Lombok 애노테이션을 활용하여 보일러플레이트 코드를 줄이고,
 * getter, setter, builder, 생성자 메서드를 자동으로 생성합니다.
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class CommonCodeMasterDTO {

    private String commCdMId;       // 공통코드마스터ID
    private String commCdMIdNm;     // 공통코드마스터ID명
    private String commCdMIdDesc;   // 공통코드 설명
    private String useYn;           // 사용여부
    private String instId;          // 등록자
    private LocalDateTime instDttm; // 등록일시
    private String updtId;          // 수정자
    private LocalDateTime updtDttm; // 수정일시

}
