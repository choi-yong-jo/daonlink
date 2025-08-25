package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.AdminAuthGrpSaveDTO;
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
@Schema(description = "관리자 권한 그룹 상세 목록", example = "관리자 권한 그룹 상세 목록")
public class ReqSaveAdminAuthGrpDTO implements Serializable {

    @Schema(description = "권한그룹목록", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpList")
    private List<AdminAuthGrpSaveDTO> adminAuthGrpList;

}
