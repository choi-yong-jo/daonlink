package com.ssg.pjt.platform.backoffice.api.system.admin.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * SrchAdminAuthGrpDtlDTO.java
 * 관리자 권한 그룹 상세 조회 요청 DTO
 *
 * @author 김윤섭
 * @since 2025-08-18
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-18	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 권한 메뉴 매핑 조회", example = "관리자 권한 메뉴 매핑 조회")
public class SrchAdminAuthMenuMappingDTO {

    @Schema(description = "관리자권한그룹고유ID", example = "")
    @JsonProperty( value = "srchAdminAuthGrpUuid")
    private String srchAdminAuthGrpUuid;    /* 관리자권한그룹고유ID */

    @Schema(description = "관리자권한고유ID", example = "")
    @JsonProperty( value = "srchAdminAuthUuid")
    private String srchAdminAuthUuid;    /* 관리자권한고유ID */
}
