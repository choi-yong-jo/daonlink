package com.daon.pjt.platform.api.bo.bbs.faq.dto.req;

import com.daon.pjt.core.config.xss.XssExclude;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * ReqSaveFaqDTO.java
 * FAQ 등록/수정 요청 DTO
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성
 *   2025-10-20	강석원			비즈니스에 맞게 수정
 * </pre>
 * @since 2025-10-16
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveFaqDTO implements Serializable {

    @Schema(description = "FAQ고유ID", example = "")
    private String faqUuid;

    @NotBlank(message = "E9100,FAQ카테고리코드")
    @Schema(description = "FAQ카테고리코드", example = "")
    private String faqCtgryCd;

    @Schema(description = "노출여부", example = "")
    private String viewYn;

    @NotBlank(message = "E9100,질문")
    @Schema(description = "질문", example = "")
    private String question;

    @XssExclude
    @NotBlank(message = "E9100,답변")
    @Schema(description = "답변", example = "")
    private String answer;
}
