package com.ssg.pjt.platform.backoffice.api.system.admin.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.AdminAuthGrpDTO;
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
public class ReqAdminAdminAuthGrpDtlListDTO implements Serializable {

    @Schema(description = "관리자권한그룹목록", example = "[]")
    @JsonProperty(value = "adminAuthGrpUuid")
    private String adminAuthGrpUuid;
}
