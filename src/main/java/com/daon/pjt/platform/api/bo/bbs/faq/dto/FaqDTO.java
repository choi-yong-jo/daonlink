package com.daon.pjt.platform.api.bo.bbs.faq.dto;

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
@Schema(description = "FAQ 목록", example = "FAQ 목록")
public class FaqDTO implements Serializable {

    @Schema(description = "FAQ고유ID", example = "")
    private String faqUuid;

    @Schema(description = "FAQ카테고리코드명", example = "")
    private String faqCtgryCdNm;

    @Schema(description = "질문", example = "")
    private String question;

    @Schema(description = "작성자", example = "")
    private String crtrNm;

    @Schema(description = "등록일", example = "")
    private String crtnDt;
}
