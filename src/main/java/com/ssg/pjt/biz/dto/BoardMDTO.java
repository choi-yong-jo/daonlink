package com.ssg.pjt.biz.dto;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@AllArgsConstructor
@RequiredArgsConstructor

@Data
public class BoardMDTO {
    private String boardUuid;      // 게시판 고유 ID
    private Integer boardSeq;      // 게시글 순번
    private String category;       // 카테고리
    private String viewTypCd;      // 보기 유형 코드
    private String urgYn;          // 긴급 여부
    private String sttDt;          // 시작 날짜
    private String sttTm;          // 시작 시간
    private String stpDt;          // 종료 날짜
    private String stpTm;          // 종료 시간
    private String title;          // 제목
    private String cntnt;          // 내용
    private String viewYn;         // 보기 여부
    private String useYn;          // 사용 여부
    private String instId;         // 등록자
    private String instNm;         // 등록자명
    private LocalDateTime instDttm; // 등록일시
    private String updtId;         // 수정자
    private String updtNm;         // 등록자명
    private LocalDateTime updtDttm; // 수정일시
}

