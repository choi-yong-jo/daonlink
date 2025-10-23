package com.daon.pjt.platform.api.bo.system.adminAuth.dto.res;

import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthAdminDTO;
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
public class ResAdminAuthAdminListDTO implements Serializable {

    @Schema(description = "전체건수", example = "144")
    @JsonProperty(value = "totalCount")
    private int totalCount;

    @Schema(description = "관리자권한 관리자 목록", example = "")
    @JsonProperty(value = "adminAuthAdminList")
    private List<AdminAuthAdminDTO> adminAuthAdminList;
}
