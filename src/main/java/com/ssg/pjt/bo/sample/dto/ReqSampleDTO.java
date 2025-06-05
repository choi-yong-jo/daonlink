package com.ssg.pjt.bo.sample.dto;

import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.time.LocalDateTime;

/**
 * packageName    : com.ssg.pjt.bo.sample.dto
 * fileName       : ReqSampleDTO
 * author         : Daonlink
 * date           : 2025-06-04 오전 9:45
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
@Data
@NoArgsConstructor // 기본 생성자 자동 생성
@AllArgsConstructor // 모든 필드를 포함한 생성자 자동 생성
@Schema(description = "[요청] Sample 등록(게시판 DB)")
public class ReqSampleDTO {
    @Hidden
    private String boardSeq;
    @Schema(description = "카테고리(공지사항:00)", example = "00" )
    private String category;
    @Schema(description = "게시판 노출 구분 코드", example = "01" )
    private String viewTypCd;
    @Schema(description = "긴급 여부", example = "Y" )
    private String urgYn;
    @Schema(description = "시작 일자", example = "20250604" )
    private String sttDt;
    @Schema(description = "시작 일시", example = "130000" )
    private String sttTm;
    @Schema(description = "종료 일자", example = "20250608" )
    private String stpDt;
    @Schema(description = "종료 일시", example = "130000" )
    private String stpTm;
    @Schema(description = "제목", example = "게시판 등록 테스트" )
    private String title;
    @Schema(description = "내용", example = "테스트 입니다." )
    private String cntnt;
    @Schema(description = "노출 여부", example = "Y" )
    private String viewYn;
    @Schema(description = "사용 여부", example = "Y" )
    private String useYn;
    @Schema(description = "등록자", example = "TEST" )
    private String instId;
    @Schema(description = "등록 일시")
    private LocalDateTime instDttm;
    @Schema(description = "수정자", example = "TEST" )
    private String updtId;
    @Schema(description = "수정 일시" )
    private LocalDateTime updtDttm;
}
