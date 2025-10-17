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
@Schema(description = "공지사항 목록", example = "공지사항 목록")
public class NoticeDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "구분", example = "")
    private String boardStatTypCd;

    @Schema(description = "시작일자", example = "")
    private String viewSttDt;

    @Schema(description = "종료일자", example = "")
    private String viewStpDt;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "작성자", example = "")
    private String crtrNm;

    @Schema(description = "등록일자", example = "")
    private String crtnDt;

}
