package com.daon.pjt.biz.common.commonCode.dto;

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
public class BizSrchCommonCodeDTO implements Serializable {

    private String srchCommCdGrpUuid; /* 공통코드그룹고유ID */
    private String srchCommCdGrpId; /* 공통코드그룹ID */
    private String srchCommCdGrpNm;  /*공통코드그룹명*/

    private String srchCommCdDtlUuid;  /*공통코드그룹상세고유ID*/
    private String srchCommCd;  /*공통코드*/
    private String srchCommCdNm;  /*공통코드명*/

    private String srchDelYn;


}
