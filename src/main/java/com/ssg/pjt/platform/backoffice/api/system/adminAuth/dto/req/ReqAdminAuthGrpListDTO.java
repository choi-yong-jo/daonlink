package com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req;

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
public class ReqAdminAuthGrpListDTO implements Serializable {

    @Schema(description = "관리자권한그룹명", example = "테스트")
    @JsonProperty( value = "srchAdminAuthGrpNm")
    private String srchAdminAuthGrpNm; /*관리자권한그룹명*/

}
