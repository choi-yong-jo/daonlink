package com.daon.pjt.core.config.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

/**
 * GlobalInterceptor 에서
 * HttpServletRequest Header 및 Token Payload 정보 추출 하여 셋팅 한다
 */
@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiHeaderDTO {

    @Schema(description = "User-Agent", example = "테스트")
    @JsonProperty( value = "hdrUserAgent")
    private String hdrUserAgent;

    @Schema(description = "Client Ip", example = "테스트")
    @JsonProperty( value = "hdrClientIp")
    private String hdrClientIp;

    @Schema(description = "관리자고유ID", example = "테스트")
    @JsonProperty( value = "hdrAdminUuid")
    private String hdrAdminUuid;

    @Schema(description = "관리자로그인ID", example = "테스트")
    @JsonProperty( value = "hdrAdminLoginId")
    private String hdrAdminLoginId;

    @Schema(description = "관리자명", example = "테스트")
    @JsonProperty( value = "hdrAdminNm")
    private String hdrAdminNm;

    @Schema(description = "Token", example = "테스트")
    @JsonProperty( value = "hdrAuthorization")
    private String hdrAuthorization;

    @Schema(description = "Access Token", example = "테스트")
    @JsonProperty( value = "hdrAccessToken")
    private String hdrAccessToken;
}
