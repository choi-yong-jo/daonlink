package com.ssg.pjt.biz.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Data
public class BoardDTO {
    private String boardUuid;            // 게시판 고유 ID
    private Integer boardSeq;            // 게시글 순번
    private String boardCtgryCd;         // 게시판 카테고리 코드
    private String viewTypCd;            // 보기 유형 코드
    private Boolean urgYn;               // 긴급 여부
    private LocalDate sttDt;             // 시작 날짜
    private LocalTime sttTm;             // 시작 시간
    private LocalDate stpDt;             // 종료 날짜
    private LocalTime stpTm;             // 종료 시간
    private String title;                // 제목
    private String cntnt;                // 내용
    private Boolean viewYn;              // 보기 여부
    private Boolean delYn;               // 사용 여부 (DEL_YN으로 변경)
    private String crtrUuid;             // 등록자
    private String crtrNm;               // 등록자명
    private LocalDateTime crtnDttm;      // 등록 일시
    private String modrUuid;             // 수정자
    private String modrNm;               // 수정자명
    private LocalDateTime modiDttm;      // 수정 일시
}