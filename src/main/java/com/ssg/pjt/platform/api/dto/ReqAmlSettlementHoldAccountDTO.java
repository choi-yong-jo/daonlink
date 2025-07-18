package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqAmlSettlementHoldAccountDTO extends ReqApiCommonDTO{

    @Schema(description = "은행코드", example = "011", required = true)
    private String bnkCd;

    @Schema(description = "계좌번호", example = "0000000000000", required = true)
    private String accNo;

    @Schema(description = "사업자번호", example = "0000000000", required = true)
    private String bizNo;
}
