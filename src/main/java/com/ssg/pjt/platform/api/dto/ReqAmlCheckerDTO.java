package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


/**
 * AML Checker API (KYC 대상 조회)
 */
@Getter
@Setter
public class ReqAmlCheckerDTO extends ReqApiCommonDTO{

    @Schema(description = "은행코드", example = "04", required = true)
    private String bnkCd;

    @Schema(description = "계좌번호", example = "0000000000000", required = true)
    private String accNo;

    @Schema(description = "사업자번호", example = "0000000000", required = true)
    private String bizNo;

}
