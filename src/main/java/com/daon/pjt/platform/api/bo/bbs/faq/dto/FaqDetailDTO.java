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
@Schema(description = "FAQ 상세", example = "FAQ 상세")
public class FaqDetailDTO implements Serializable {

    @Schema(description = "FAQ고유ID", example = "")
    private String faqUuid;

    @Schema(description = "노출구분", example = "")
    private String faqCtgryCd;

    @Schema(description = "노출여부", example = "")
    private String viewYn;

    @Schema(description = "질문", example = "")
    private String question;

    @Schema(description = "답변", example = "")
    private String answer;
}
