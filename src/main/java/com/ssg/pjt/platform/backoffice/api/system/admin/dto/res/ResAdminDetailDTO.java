package com.ssg.pjt.platform.backoffice.api.system.admin.dto.res;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.AdminDetailDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "관리자 상세", example = "관리자 상세")
public class ResAdminDetailDTO {

    @Schema(description = "관리자 권한 목록", example = "")
    @JsonProperty( value = "adminDetail")
    private AdminDetailDTO adminDetail;

}
