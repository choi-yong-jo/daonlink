package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto;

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
@Schema(description = "관리자 권한 관리자 목록", example = "관리자 권한 관리자 목록")
public class AdminAuthAdminDTO  implements Serializable {

    @Schema(description = "관리자 고유ID", example = "admin-uuid-123")
    @JsonProperty(value = "adminUuid")
    private String adminUuid;

    @Schema(description = "관리자 이름", example = "홍길동")
    @JsonProperty(value = "adminNm")
    private String adminNm;

    @Schema(description = "관리자로그인ID", example = "test")
    @JsonProperty(value = "adminLoginId")
    private String adminLoginId;


}
