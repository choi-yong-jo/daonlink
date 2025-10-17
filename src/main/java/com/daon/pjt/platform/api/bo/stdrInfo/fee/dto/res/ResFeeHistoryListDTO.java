package com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res;


import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.FeeHistoryListDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResFeeHistoryListDTO.java
 * 수수료 이력 조회 요청 응답 DTO
 *
 * @author 황인휘
 * @since 2025-10-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	황인휘				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResFeeHistoryListDTO {

    @Schema(description = "전체건수", example = "144")
    private int totalCount;

    private List<FeeHistoryListDTO> feeHistoryList;

}
