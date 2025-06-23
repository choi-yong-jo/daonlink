package com.ssg.pjt.biz.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResDepositBalanceInquiryDataDTO {

    private String bnkCd;
    private String accNo;
    private String acctTxday;
    private String currUnit;
    private String txCurBal;

}
