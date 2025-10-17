package com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res;


import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyChangeHistoryListDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResCompanyListDTO.java
 * 업체 조회 요청 응답 DTO
 *
 * @author 황인휘
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-15	황인휘				최초 작성
 * </pre>
 * @since 2025-10-15
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResCompanyChangeHistoryListDTO {

    @Schema(description = "전체건수", example = "144")
    private Integer totalCount;

    private List<CompanyChangeHistoryListDTO> companyChangeHistoryList;

}
