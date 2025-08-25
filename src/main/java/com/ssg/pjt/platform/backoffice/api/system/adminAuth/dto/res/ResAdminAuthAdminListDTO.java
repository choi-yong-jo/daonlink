package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.AdminAuthAdminDTO;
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
@Schema(description = "관리자 권한 관리자 목록", example = "관리자 권한 관리자 목록")
public class ResAdminAuthAdminListDTO  implements Serializable {

    @Schema(description = "관리자권한 관리자 목록", example = "")
    @JsonProperty( value = "adminAuthAdminList")
    private List<AdminAuthAdminDTO> adminAuthAdminList;
}
