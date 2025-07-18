package com.ssg.pjt.platform.api.dto;

import lombok.*;

/**
 * 지불 지시 대상 테이블 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResPaymentResultDTO {
    private String uuid;        //
    private String bnkCd;       //
    private String accNo;       //
    private String bizNo;       //
    private String amlSt;       //
    private String rejectYn;    //
    private String rejectDt;    //
    private String releaseDt;   //


}
