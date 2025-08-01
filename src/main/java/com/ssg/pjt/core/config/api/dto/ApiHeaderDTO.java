package com.ssg.pjt.core.config.api.dto;

import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
public class ApiHeaderDTO {
    private String userAgent;
    private String clientIp;
    private String adminUuid;
    private String adminLoginId;
    private String adminNm;
    private String authorization;
    private String accessToken;
}
