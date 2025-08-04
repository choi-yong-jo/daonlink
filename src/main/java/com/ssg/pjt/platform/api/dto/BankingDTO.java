package com.ssg.pjt.platform.api.dto;

import lombok.*;

import java.util.Date;

/**
 * BankingDTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class BankingDTO {
    private String bnkCd;       //
    private String bnkAccNo;        //



    private String bnkAccNm;        //

    private String rsltCd;        //
    private String rsltMsg;        //
}
