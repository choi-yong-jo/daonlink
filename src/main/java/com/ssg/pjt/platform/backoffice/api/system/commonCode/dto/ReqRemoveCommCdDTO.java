package com.ssg.pjt.platform.backoffice.api.system.commonCode.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

/**
 * ReqRemoveCommCdDTO.java
 * 삭제시 사용하는 공통코드 DTO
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
public class ReqRemoveCommCdDTO {

//    @NotBlank(message = "E9100,공통코드그룹삭제")
//    @Min(1)
    @Schema(description = "공통코드그룹 삭제 목록", example = "")
    @JsonProperty( value = "commCdMstList")
    List<String> commonCodeMstList;

//    @NotBlank(message = "E9100,공통코드그룹고유ID")
    @Schema(description = "공통코드그룹고유ID", example = "")
    @JsonProperty( value = "commCdGrpUuid")
    private String srchCommCdGrpUuid; /* 공통코드그룹UUID */

//    @NotBlank(message = "E9100,공통코드삭제")
//    @Min(1)
    @Schema(description = "공통코드상세 삭제 목록", example = "")
    @JsonProperty( value = "commCdDtlList")
    private List<String> srchCommCdDtlList; /* 공통코드상세 삭제 목록 */

}
