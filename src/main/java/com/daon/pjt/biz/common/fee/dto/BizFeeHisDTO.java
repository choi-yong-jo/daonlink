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
    private String changeTypCd;         //변경구분코드
    private String changeTypNm;         //변경구분코드명
    private String feeUuid;         //수수료고유id
    private String companyUuid;     //업체고유id
    private String feeSeq;          //수수료순번
    private String feeGrpCd;        //수수료그룹코드
    private String feeTypCd;        //수수료구분코드
    private String feeTypNm;        //수수료구분코드명
    private String payMethodTypCd;  //결제수단구분코드
    private String payMethodTypNm;  //결제수단구분코드명
    private String payMethodCd;     //결제수단코드
    private String payMethodNm;     //결제수단코드명
    private String feeAmtTypCd;     //수수료금액구분코드
    private String feeAmtTypNm;     //수수료금액구분코드명
    private String feeMinAmt;       //최저수수료금액
    private String feeVal;          //수수료값(율/금액)
    private String feeSttDt;        //수수료시작일자
    private String feeStpDt;        //수수료종료일자
    private String apprStatCd;      //결재상태코드

    private String delYn;
    private String crtrUuid;
    private LocalDateTime crtnDttm;
    private String modrUuid;
    private String modrNm;
    private LocalDateTime modiDttm;

}