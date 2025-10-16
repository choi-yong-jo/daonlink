package com.daon.pjt.biz.common.company.dto;

import com.daon.pjt.core.extend.dto.CommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizFeeMstDTO extends CommonDTO implements Serializable {
    private String feeUuid;     //수수료고유id
    private String companyUuid;     //업체고유id
    private String feeSeq;      //수수료순번
    private String feeTypCd;            //수수료구분코드
    private String feeTypDtlCd;     //수수료구분상세코드
    private String feeAmtTypCd;     //수수료금액구분코드
    private String feeCurCd;            //수수료통화코드
    private String feeRt;      //수수료율
    private String feeAmt;      //수수료금액
    private String feeSttDt;            //수수료시작일자
    private String feeStpDt;            //수수료종료일자
    private String apprStatCd;       //결재상태코드
    private String delYn; // 삭제여부
    private String crtrUuid; // 생성자고유ID
    private String crtrNm; // 생성자명
    private String crtnDttm; // 생성일시
    private String modrUuid; // 변경자고유ID
    private String modrNm; // 변경자명
    private String modiDttm; // 변경일시


    private String feeStatCd;       //수수료상태코드
}