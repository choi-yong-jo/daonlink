package com.daon.pjt.platform.api.bo.bbs.faq.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * ReqRemoveFaqDTO.java
 * FAQ 삭제 요청 응답 DTO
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResRemoveFaqDTO implements Serializable {

    @Schema(description = "FAQ 목록", example = "")
    @JsonProperty(value = "faqUuidList")
    private List<String> faqUuidList;
}
