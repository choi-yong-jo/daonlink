package com.daon.pjt.platform.api.bo.dashboard.user.dto.req;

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
public class ReqSaveAdminPwDTO implements Serializable {

    @Schema(description = "현재 관리자비밀번호", example = "admin01")
    private String oleAdminPw;

    @Schema(description = "변경할 관리자비밀번호", example = "admin01")
    private String newAdminPw;

    @Schema(description = "변경할 관리자비밀번호 확인", example = "admin01")
    private String newAdminPwConf;

}
