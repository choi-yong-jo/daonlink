package com.daon.pjt.platform.api.bo.system.adminAuth.dto.req;

import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthGrpDtlDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
public class ReqRemoveAdminAuthGrpDtlDTO implements Serializable {

    @Schema(description = "권한그룹상세목록", example = "")
    @JsonProperty(value = "adminAuthGrpDtlList")
    private List<AdminAuthGrpDtlDTO> adminAuthGrpDtlList;

}
