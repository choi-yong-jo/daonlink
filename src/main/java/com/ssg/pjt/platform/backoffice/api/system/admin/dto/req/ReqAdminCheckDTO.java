package com.ssg.pjt.platform.backoffice.api.system.admin.dto.req;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 중복 체크", example = "관리자 중복 체크")
public class ReqAdminCheckDTO {
    @JsonProperty(value = "chkAdminLoginId")
    @Schema(description = "관리자 로그인 ID", example = "admin123")
    private String adminLoginId;
}
