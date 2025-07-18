package com.ssg.pjt.platform.backoffice.login.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResLoginDTO {

    /**
     * 인증 토큰
     */
    @Schema(description = "Access Token", example = "eyJ0eXAiOiJKV1QiLC...")
    private String accessToken;

    private String resultCode;
    private String resultMsg;
}
