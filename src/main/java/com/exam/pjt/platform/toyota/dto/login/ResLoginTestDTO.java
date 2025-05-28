package com.exam.pjt.platform.toyota.dto.login;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResLoginTestDTO {

    /**
     * 인증 토큰
     */
    @Schema(description = "Access Token", example = "eyJ0eXAiOiJKV1QiLC...")
    private String accessToken;

    private String resultCode;
    private String resultMsg;
}
