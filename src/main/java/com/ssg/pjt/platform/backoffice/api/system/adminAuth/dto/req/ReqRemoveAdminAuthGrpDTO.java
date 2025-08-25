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
public class ReqRemoveAdminAuthGrpDTO implements Serializable {

    @Schema(description = "권한그룹목록", example = "user-uuid-456")
    @JsonProperty(value = "adminAuthGrpList")
    private List<String> adminAuthGrpList;

}
