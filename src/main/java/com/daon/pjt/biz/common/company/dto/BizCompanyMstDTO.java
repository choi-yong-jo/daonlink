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
public class BizCompanyMstDTO extends CommonDTO implements Serializable {
    private String companyUuid;         //업체고유id
    private String companyTypCd;            //업체구분코드
    private String companyCd;            //업체코드
    private String companyNm;            //업체명
    private String bizNum;            //사업자번호
    private String corpNum;            //법인번호
    private String industryCd;            //업종코드
    private String bizTypCd;            //업태코드
    private String presidentNm;            //대표자명
    private String mainCallNum;            //대표전화번호
    private String companyZipCd;            //우편번호
    private String companyAddr;            //업체주소
    private String companyDtlAddr;            //업체상세주소
    private String contractSttDt;            //계약시작일자
    private String contractStpDt;            //계약종료일자
    private String delYn;            //삭제여부
    private String crtrUuid;            //생성자고유id
    private String crtnDttm;            //생성일시
    private String modrUuid;            //변경자고유id
    private String modiDttm;            //변경일시

}