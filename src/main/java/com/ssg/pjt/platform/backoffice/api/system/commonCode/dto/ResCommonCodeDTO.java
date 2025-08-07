package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

/**
 * ResCommonCodeDTO.java
 * 공통코드 조회요청 응답 DTO
 *
 * @author 김윤섭
 * @since 2025-07-31
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-31	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResCommonCodeDTO {
    
    @Schema(description = "공통코드상세목록", example = "")
    @JsonProperty( value = "commCdDtlList")
    private List<BizCommonCodeDtlDTO> commCdDtlList;

    @Schema(description = "공통코드마스터목록", example = "")
    @JsonProperty( value = "commCdMstList")
    private List<BizCommonCodeMstDTO> commCdMstList;

}
