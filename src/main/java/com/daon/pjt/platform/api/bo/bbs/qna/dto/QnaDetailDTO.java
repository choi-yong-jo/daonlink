package com.daon.pjt.platform.api.bo.bbs.faq.dto;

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
@Schema(description = "공지사항 상세", example = "공지사항 상세")
public class FaqDetailDTO implements Serializable {

    @Schema(description = "게시판 고유 ID", example = "")
    private String boardUuid;

    @Schema(description = "제목", example = "")
    private String title;

    @Schema(description = "노출구분", example = "공지사항")
    private String boardCtgryCd;

    @Schema(description = "노출여부", example = "")
    private String viewYn;

    @Schema(description = "내용", example = "")
    private String cntnt;
}
