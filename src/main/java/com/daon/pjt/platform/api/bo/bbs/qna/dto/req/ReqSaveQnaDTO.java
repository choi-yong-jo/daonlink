package com.daon.pjt.platform.api.bo.bbs.qna.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * ReqSaveQnaDTO.java
 * Qna 등록 요청 DTO
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림			최초 작성
 *   2025-10-20	강석원			비즈니스 로직에 따른 수정
 * </pre>
 * @since 2025-10-16
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveQnaDTO implements Serializable {

    @Schema(description = "QNA고유ID", example = "")
    private String qnaUuid;

    @NotBlank(message = "E9100,제목")
    @Schema(description = "제목", example = "")
    private String title;

    @NotBlank(message = "E9100,질문")
    @Schema(description = "질문", example = "")
    private String question;
}
