package com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * ReqCompanyListDTO.java
 * 업체 조회 요청 DTO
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
public class ReqCompanyListDTO {

    @Schema(description = "업체명", example = "")
    private String srchCompanyNm;

    @Schema(description = "업체코드", example = "")
    private String srchCompanyCd;

    @Schema(description = "사업자번호", example = "")
    private String srchBizNum;

    @Schema(description = "출력시작행번호", example = "")
    private Integer offset;

    @Schema(description = "출력행수", example = "")
    private Integer limit;

}
