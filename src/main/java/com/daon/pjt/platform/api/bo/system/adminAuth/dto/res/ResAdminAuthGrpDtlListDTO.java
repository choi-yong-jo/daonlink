package com.daon.pjt.platform.api.bo.system.adminAuth.dto.res;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDtlDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ResAdminAuthGrpDtlListDTO {

    @Schema(description = "관리자 권한 상세 목록", example = "")
    @JsonProperty( value = "adminAuthGrpDtlList")
    private List<AdminAuthGrpDtlDTO> adminAuthGrpDtlList;

}
