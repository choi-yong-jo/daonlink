package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
public class ReqDepositBalanceInquiryDTO {

    @Schema(description = "요청시스템 소분류", example = "1", required = true)
    private Integer partnerSCode;

    @Schema(description = "조회일", example = "20250618", required = true)
    private String acctTxday;
}
