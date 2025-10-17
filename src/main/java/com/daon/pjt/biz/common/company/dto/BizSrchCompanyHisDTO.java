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
public class BizSrchCompanyHisDTO extends SrchCommonDTO {
    private String companyUuid;   //업체고유id
    private String sttDt;   //조회시작일자
    private String stpDt;   //조회종료일자

}