package com.ssg.pjt.platform.api.dto;

import lombok.*;

/**
 * BankingDTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResBankingDTO {
    private String bnkCd;       //
    private String bnkAccNo;        //
    private String bnkAccNm;        //
    private String bnkAccCntnt;
    private String rsltCd;        //
    private String rsltMsg;        //
}
