package com.ssg.pjt.core.config.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApiHeaderDTO {
    private String hdrUserAgent;
    private String hdrClientIp;
    private String hdrAdminUuid;
    private String hdrAdminLoginId;
    private String hdrAdminNm;
    private String hdrAuthorization;
    private String hdrAccessToken;
}
