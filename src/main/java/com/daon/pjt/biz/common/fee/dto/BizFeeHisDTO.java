package com.daon.pjt.biz.common.fee.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizFeeHisDTO extends CommonDTO implements Serializable {
    private String feeHisUuid;
    private String feeUuid;
    private String companyUuid;
    private String feeSeq;
    private String feeGrpCd;
    private String feeTypCd;
    private String payMethodTypCd;
    private String payMethodCd;
    private String feeAmtTypCd;
    private String feeMinAmt;
    private String feeVal;
    private String feeSttDt;
    private String feeStpDt;
    private String apprStatCd;

    private String delYn;
    private String crtrUuid;
    private LocalDateTime crtnDttm;
    private String modrUuid;
    private String modrNm;
    private LocalDateTime modiDttm;

}