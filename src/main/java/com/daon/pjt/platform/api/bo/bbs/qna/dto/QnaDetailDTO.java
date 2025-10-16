package com.daon.pjt.platform.api.bo.bbs.qna.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "Q&A 상세", example = "Q&A 상세")
public class QnaDetailDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "내용", example = "")
    private String cntnt;

    @Schema(description = "답글내용", example = "")
    private String replyCntnt;
}
