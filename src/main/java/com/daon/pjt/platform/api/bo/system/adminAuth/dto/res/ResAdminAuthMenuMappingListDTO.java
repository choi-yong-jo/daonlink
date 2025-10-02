package com.daon.pjt.platform.api.bo.system.adminAuth.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.daon.pjt.platform.api.bo.system.adminAuth.dto.AdminAuthMenuMappingListDTO;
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
public class ResAdminAuthMenuMappingListDTO {

    @Schema(description = "관리자권한메뉴목록", example = "[]")
    @JsonProperty(value = "adminAuthMenuMappingList")
    private List<AdminAuthMenuMappingListDTO> adminAuthMenuMappingList;

}
