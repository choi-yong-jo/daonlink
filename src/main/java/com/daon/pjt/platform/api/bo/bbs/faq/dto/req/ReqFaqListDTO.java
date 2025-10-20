package com.daon.pjt.platform.api.bo.bbs.faq.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * ReqFaqListDTO.java
 * FAQ 조회 요청 DTO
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
public class ReqFaqListDTO {
    
    @Schema(description = "FAQ카테고리코드", example = "")
    private String faqCtgryCd;

    @Schema(description = "질문", example = "")
    private String srchQuestion;

    @Schema(description = "검색시작일자", example = "")
    private String srchSttDt;

    @Schema(description = "검색종료일자", example = "")
    private String srchStpDt;

    @Schema(description = "작성자", example = "")
    private String srchCrtrNm;

    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @Schema(description = "출력행수", example = "")
    private Integer limit;
}
