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
@Schema(description = "Q&A 상세", example = "Q&A 상세")
public class QnaDetailDTO implements Serializable {

    @Schema(description = "QNA고유ID", example = "")
    private String qnaUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "질문", example = "")
    private String question;

    @Schema(description = "답변", example = "")
    private String answer;
}
