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
public class BizSrchCompanyMstDTO extends CommonDTO implements Serializable {
    private String srchCompanyNm;   //업체명
    private String srchCompanyCd;            //업체코드
    private String srchBizNum;            //사업자번호
}