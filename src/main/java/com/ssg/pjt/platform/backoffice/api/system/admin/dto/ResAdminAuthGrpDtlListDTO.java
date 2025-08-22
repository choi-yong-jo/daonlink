package com.ssg.pjt.platform.backoffice.api.system.admin.dto;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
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
@Schema(description = "관리자 권한 상세 목록", example = "관리자 권한 상세 목록")
public class ResAdminAuthGrpDtlListDTO {

    @Schema(description = "관리자 권한 상세 목록", example = "")
    @JsonProperty( value = "adminAuthGrpDtlList")
    private List<AdminAuthGrpDtlDTO> adminAuthGrpDtlList;

}
