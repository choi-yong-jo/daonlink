package com.ssg.pjt.platform.api.dto;

import lombok.*;

/**
 * 정산중지/해제 대상 테이블 DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResAmlQueryResponseDTO {
    private String uuid;        //
    private String rejectYn;        //
    private String bnkCd;        //
    private String accNo;        //
    private String bizNo;        //
    private String amlSt;        //
    private String rejectDt;        //
    private String releaseDt;        //

}
