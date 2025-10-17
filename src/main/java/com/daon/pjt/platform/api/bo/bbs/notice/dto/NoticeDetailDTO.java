package com.daon.pjt.platform.api.bo.bbs.notice.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "공지사항 상세", example = "공지사항 상세")
public class NoticeDetailDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "공지구분", example = "일반")
    private String boardStatTypCd;

    @Schema(description = "노출구분", example = "공지사항")
    private String boardCtgryCd;

    @Schema(description = "노출여부", example = "")
    private String viewYn;

    @Schema(description = "노출 시작 일자", example = "다온시스템")
    private String viewSttDt;

    @Schema(description = "노출 종료 일자", example = "123-45-67890")
    private String viewStpDt;

    @Schema(description = "내용", example = "")
    private String cntnt;

    @Schema(description = "첨부파일 연결 고유UUID", example = "file-uuid-123")
    private String atchmflCnncUuid;

    @Schema(description = "첨부파일 Uuid", example = "combined-file-uuid-123")
    private String combineUuid;

}
