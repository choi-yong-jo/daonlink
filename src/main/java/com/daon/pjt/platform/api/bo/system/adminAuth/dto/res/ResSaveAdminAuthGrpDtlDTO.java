package com.daon.pjt.platform.api.bo.system.adminAuth.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDtlSaveDTO;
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
public class ResSaveAdminAuthGrpDtlDTO implements Serializable {


    @Schema(description = "관리자권한그룹고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자권한그룹상세고유ID", example = "")
    @JsonProperty(value = "adminAuthGrpDtlList")
    private List<AdminAuthGrpDtlSaveDTO> adminAuthGrpDtlList;
}
