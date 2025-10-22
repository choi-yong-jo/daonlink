package com.daon.pjt.platform.api.bo.bbs.qna.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Builder
@Data
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Q&A 목록", example = "Q&A 목록")
public class QnaDTO implements Serializable {

    @Schema(description = "QNA고유ID", example = "")
    private String qnaUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "작성자", example = "")
    private String crtrNm;

    @Schema(description = "등록일", example = "")
    private String crtnDt;

    @Schema(description = "답변여부", example = "")
    private String answerYn;
}
