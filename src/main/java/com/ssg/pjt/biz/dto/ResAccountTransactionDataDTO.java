package com.ssg.pjt.biz.dto;

import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResAccountTransactionDataDTO {

    private String acctTxday;
    private String acct_txday_seq;
    private String currUnit;
    private String acctTxtime;
    private String jeokyo;
    private String inoutGubun;
    private String txAmt;
    private String txCurBal;
    private String bigo;


}
