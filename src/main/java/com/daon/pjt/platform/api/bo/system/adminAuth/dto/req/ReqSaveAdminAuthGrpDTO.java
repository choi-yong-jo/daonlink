package com.daon.pjt.platform.api.bo.system.adminAuth.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
public class ReqSaveAdminAuthGrpDTO implements Serializable {

    @Schema(description = "권한그룹관리고유id", example = "")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자권한그룹명", example = "")
    private String adminAuthGrpNm;

    @Schema(description = "관리자권한그룹설명", example = "")
    private String adminAuthGrpDesc;

}