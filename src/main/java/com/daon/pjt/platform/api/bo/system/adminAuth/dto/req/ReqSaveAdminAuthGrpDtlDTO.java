package com.daon.pjt.platform.api.bo.system.adminAuth.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ReqSaveAdminAuthGrpDtlDTO {

    @Schema(description = "관리자권한그룹고유ID", example = "")
    private String adminAuthGrpUuid;

    @Schema(description = "관리자권한고유id", example = "")
    private String adminAuthUuid;

    @Schema(description = "관리자 권한 설명", example = "")
    private String adminAuthDesc;

    @Schema(description = "관리자 권한 명", example = "")
    private String adminAuthNm;

}