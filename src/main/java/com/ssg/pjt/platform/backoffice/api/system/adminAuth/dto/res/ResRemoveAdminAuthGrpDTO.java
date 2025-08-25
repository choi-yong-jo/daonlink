package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res;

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
@Schema(description = "관리자 권한 그룹 저장", example = "관리자 권한 그룹 저장")
public class ResRemoveAdminAuthGrpDTO implements Serializable {

    @Schema(description = "관리자권한그룹고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자권한그룹고유ID", example = "")
    @JsonProperty(value = "adminAuthGrpList")
    private List<String> adminAuthGrpList;

}
