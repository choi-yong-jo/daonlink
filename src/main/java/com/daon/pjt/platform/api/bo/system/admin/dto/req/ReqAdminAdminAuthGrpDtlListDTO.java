package com.daon.pjt.platform.api.bo.system.admin.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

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
