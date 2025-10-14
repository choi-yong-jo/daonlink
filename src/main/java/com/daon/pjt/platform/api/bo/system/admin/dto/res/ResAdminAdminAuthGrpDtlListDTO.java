package com.daon.pjt.platform.api.bo.system.admin.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDtlDTO;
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
public class ResAdminAdminAuthGrpDtlListDTO implements Serializable {

    @Schema(description = "관리자권한그룹상세목록", example = "[]")
    @JsonProperty(value = "adminAuthGrpDtlList")
    private List<AdminAuthGrpDtlDTO> adminAuthGrpDtlList;
}
