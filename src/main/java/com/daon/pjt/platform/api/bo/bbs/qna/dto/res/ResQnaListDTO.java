package com.daon.pjt.platform.api.bo.bbs.qna.dto.res;


import com.daon.pjt.platform.api.bo.bbs.qna.dto.QnaDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.List;

/**
 * ResQnaListDTO.java
 * Qna 요청 응답 DTO
 *
 * @author 김예림
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	김예림		    최초 작성
 *   2025-10-20	강석원			비즈니스 로직에 따른 수정
 * </pre>
 * @since 2025-10-16
 */
@Data
@Builder
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResQnaListDTO {

    @Schema(description = "전체건수", example = "144")
    private int totalCount;

    private List<QnaDTO> qnaList;

}
