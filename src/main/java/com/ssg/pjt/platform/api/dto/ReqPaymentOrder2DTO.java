package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.math.BigDecimal;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ReqPaymentOrder2DTO extends ReqApiCommonDTO{
    @Schema(description = "apiKey", example = "NQ8BW95FPXL42JMV7KAR6", required = true)
    private String apiKey;                //H APIKEY
    @Schema(description = "transId", example = "9e8591b4acd481f920882ae34664b43", required = true)
    private String transId;              //H 트랜잭션ID(UUID)
    @Schema(description = "totalAmt", example = "12000000", required = true)
    private String totalAmt;             //총금액
    private String totalCnt;             //총건수
    private String salesDepositTotalAmt; //판매예치금총금액
    private String productTotalAmt;      //상품대금총금액
    private String groupKey;             //그룹키-지급지시 분할에 대한 묶음KEY
    private String groupStatus;          //전문종료상태(I.진행중, E.완료-완료인 경우 지불상세.지불확정여부 Y 처리)
    @Schema(description = "payoutScheduledDate", example = "20250720123000", required = true)
    private String payoutScheduledDate;  //송금예정 일시
    @Schema(description = "실시간송금여부", example = "Y", required = true)
    private String payoutType;           //실시간송금여부

    private String payoutTotalAmt; //분할건에 대한 총금액

    @Schema(description = "partnerSCode", example = "3", required = true)
    private String partnerSCode; //요청시스템 소분류
    @Schema(description = "파트너요청시스템거래번호", example = "3000001", required = true)
    private String partnerPayoutSeq; //요청시스템거래번호(소분류+SEQ)
    @Schema(description = "송금액", example = "120000.00", required = true)
    private String payoutReqMoney;   //송금액
    private String salesDepositAmt;  //판매예치금
    private String productAmt;       //상품대금
    private String kycExemptYn;      //KYC인증제외여부
    private String bankCode;         //은행코드
    private String accountNo;        //입금계좌번호
    private String ciNo;             //CI번호
    private String corpNo;           //사업자번호
    @Schema(description = "파트너요청시스템거래번호", example = "출금계좌적요", required = true)
    private String withdrawMemo;     //출금계좌적요
    @Schema(description = "입금계좌적요", example = "입금계좌적요", required = true)
    private String depositMemo;      //입금계좌적요
    @Schema(description = "지불확정여부", example = "Y", required = true)
    private String payConfirmYn;      //지불확정여부






}
