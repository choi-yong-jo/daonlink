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
@Schema(description = "Q&A 목록", example = "Q&A 목록")
public class QnaListDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "작성자", example = "")
    private String crtrNm;

    @Schema(description = "등록일", example = "")
    private String crtnDttm;


}
