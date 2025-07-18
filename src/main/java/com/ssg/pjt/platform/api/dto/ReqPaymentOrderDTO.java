package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqPaymentOrderDTO extends ReqApiCommonDTO{

    @Schema(description = "파트너요청시스템코드", example = "3", required = true)
    private String reqCode;

    @Schema(description = "파트너요청시스템거래번호", example = "3000001", required = true)
    private String reqSeq;

    @Schema(description = "송금액", example = "0000000000", required = true)
    private String sendAmt;

    @Schema(description = "은행코드", example = "011", required = true)
    private String bnkCd;

    @Schema(description = "입금계좌번호", example = "0000000000000", required = true)
    private String inAccNo;

    @Schema(description = "사업자번호", example = "0000000000", required = true)
    private String bizNo;

    @Schema(description = "실시간송금여부", example = "N", required = true)
    private String prcYn;

    @Schema(description = "출금계좌적요", example = "출금계좌적용", required = false)
    private String outAccRmk;

    @Schema(description = "입금계좌적요", example = "입금계좌적요", required = false)
    private String inAccRmk;

}
