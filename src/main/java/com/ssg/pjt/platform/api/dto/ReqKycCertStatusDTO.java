package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "KYC Cert CDD, EDD 상태 확인")
public class ReqKycCertStatusDTO extends ReqApiCommonDTO{

    @Schema(description = "CI", example = "9999999999", required = true)
    private String ciNo;

    @Schema(description = "사업자등록번호", example = "2208183676", required = true)
    private String bizNo;

    @Schema(description = "고객유형 01:개인, 02:개인사업자, 03:법인사업자 ", example = "01", required = true)
    private String customerType;

    @Schema(description = "테스트 유형", example = "1", required = true)
    private String caseType;

}
