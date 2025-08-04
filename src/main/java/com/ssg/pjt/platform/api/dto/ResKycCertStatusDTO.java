package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "KYC Cert CDD, EDD 상태 결과값")
public class ResKycCertStatusDTO {

    @Schema(description = "CDD_상태코드", example = "0", required = true)
    private String cddStatusCode;

    @Schema(description = "CDD_상태_상세_코드", example = "0", required = true)
    private String cddStatusDetailCode;

    @Schema(description = "CDD_상태_상세_메시지", example = "Return Message", required = true)
    private String cddStatusDetailMessage;

}
