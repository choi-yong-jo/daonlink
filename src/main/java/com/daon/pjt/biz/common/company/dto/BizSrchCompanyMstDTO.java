package com.daon.pjt.biz.common.company.dto;

import com.daon.pjt.core.extend.dto.SrchCommonDTO;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.SuperBuilder;

@Data
@SuperBuilder
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties(ignoreUnknown = true)
public class BizSrchCompanyMstDTO extends SrchCommonDTO {
    private String companyUuid;   //업체고유id
    private String companyNm;   //업체명
    private String companyCd;   //업체코드
    private String bizNum;      //사업자번호

}