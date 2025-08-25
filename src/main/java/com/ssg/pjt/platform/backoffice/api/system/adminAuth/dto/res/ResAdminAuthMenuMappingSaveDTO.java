package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.AdminAuthMenuMappingSaveDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 권한 메뉴 매핑 목록", example = "관리자 권한 메뉴 매핑 목록")
public class ResAdminAuthMenuMappingSaveDTO implements Serializable {

    @Schema(description = "관리자권한그룹고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자권한그룹상세고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthUuid")
    private String adminAuthUuid;

    @Schema(description = "권한그룹상세목록", example = "user-uuid-456")
    @JsonProperty(value = "authMenuMappingList")
    private List<AdminAuthMenuMappingSaveDTO> authMenuMappingList;

}
