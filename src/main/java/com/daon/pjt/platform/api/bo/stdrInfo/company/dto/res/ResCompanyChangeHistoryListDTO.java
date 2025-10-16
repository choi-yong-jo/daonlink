package com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res;


import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyChangeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.CompanyListDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResCompanyListDTO.java
 * 업체 조회 요청 응답 DTO
 *
 * @author 황인휘
 * @since 2025-10-15
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-15	황인휘				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResCompanyChangeHistoryListDTO {

    @Schema(description = "현재페이지", example = "1")
    private int currentPage;

    @Schema(description = "페이지사이즈", example = "10")
    private int pageSize;

    @Schema(description = "전체건수", example = "144")
    private int totalCount;

    private List<CompanyChangeHistoryListDTO> companyChangeHistoryList;

}
