package com.ssg.pjt.biz.dto;

import lombok.*;

import java.time.LocalDateTime;

/**
 * 정산중지/해제 대상 테이블 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class AmlSettlementHoldDTO {
    private String uuid;        //
    private String rejectYn;        //
    private String amlSt;           //
    private String bnkCd;          //
    private String acctNo;       //
    private String bizNo;          //
    private String rejectDt;          //
    private String releaseDt;          //



}
