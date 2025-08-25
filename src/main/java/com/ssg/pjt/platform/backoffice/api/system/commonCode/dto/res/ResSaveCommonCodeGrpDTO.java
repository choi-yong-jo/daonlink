package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.res;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

/**
 * ResSaveCommonCodeGrpDTO.java
 * 등록/수정시 사용하는 공통코드상세 DTO
 *
 * @author 김윤섭
 * @since 2025-08-11
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-11	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "공통코드그룹저장", example = "")
public class ResSaveCommonCodeGrpDTO implements Serializable {

    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty( value = "commCdGrpUuid")
    private String commCdGrpUuid;   // 공통코드그룹고유ID

}
