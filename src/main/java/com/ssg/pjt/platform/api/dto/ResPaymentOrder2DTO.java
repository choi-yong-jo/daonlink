package com.ssg.pjt.platform.api.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;
import jakarta.validation.Valid;
import java.util.List;

/**
 * 지불 지시 대상 테이블 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor

public class ResPaymentOrder2DTO {
    private String apiKey;
    private String transId;
    private String resultCode;
    private String resultMsg;

    private String partnerSCode;
    private String partnerPayoutSeq;
    private String payoutReqMoney;
    private String salesDepositAmt;
    private String productAmt;
    private String kycExemptYn;
    private String payoutScheduledDate;
    private String bankCode;
    private String accountNo;
    private String corpNo;
    private String ciNo;
    private String withdrawMemo;
    private String depositMemo;
    private String txCode;
    private String txMsg;





}
