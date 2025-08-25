package com.ssg.pjt.platform.backoffice.api.system.admin.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

/**
 * ResSaveAdminDTO.java
 * 관리자 등록/수정 요청 응답 DTO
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
@Schema(description = "관리자 등록/수정 응답", example = "관리자 등록/수정 응답")
public class ResAdminSaveDTO implements Serializable {

    @Schema(description = "관리자고유ID", example = "")
    @JsonProperty( value = "adminUuid")
    private String adminUuid;     /* 관리자고유ID */

}
