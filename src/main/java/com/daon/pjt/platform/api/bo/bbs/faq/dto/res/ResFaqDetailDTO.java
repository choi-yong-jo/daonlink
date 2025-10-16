package com.daon.pjt.platform.api.bo.bbs.faq.dto.res;

import com.daon.pjt.platform.api.bo.bbs.faq.dto.FaqDetailDTO;
import com.daon.pjt.platform.api.bo.bbs.notice.dto.NoticeDetailDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;
/**
 * ResFaqDetailDTO.java
 * FAQ 상세 요청 응답 DTO
 *
 * @author 김예림
 * @since 2025-10-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림		    최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResFaqDetailDTO {

    @Schema(description = "FAQ 상세 정보", example = "")
    private
    FaqDetailDTO faqDetail;

}
