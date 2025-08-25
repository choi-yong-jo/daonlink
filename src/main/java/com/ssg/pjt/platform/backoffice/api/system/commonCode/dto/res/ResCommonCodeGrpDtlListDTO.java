package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.CommonCodeGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.CommonCodeGrpListDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.util.List;

/**
 * ResCommonCodeGrpDtlListDTO.java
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
@Schema(description = "공통코드그룹상세목록", example = "")
public class ResCommonCodeGrpDtlListDTO implements Serializable {

    @Schema(description = "공통코드그룹상세목록", example = "")
    @JsonProperty( value = "commCdGrpDtlList")
    private List<CommonCodeGrpDtlListDTO>  commCdGrpDtlList;

}
