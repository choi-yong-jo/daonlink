package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req;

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

    @Schema(description = "관리자권한그룹고유ID", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;

    @Schema(description = "권한그룹상세고유ID목록", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpDtlList")
    private List<String> adminAuthGrpDtlList;

}
