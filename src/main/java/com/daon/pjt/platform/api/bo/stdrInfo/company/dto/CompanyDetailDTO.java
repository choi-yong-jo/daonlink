package com.daon.pjt.platform.api.bo.stdrInfo.company.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "업체 목록", example = "업체 목록")
public class CompanyDetailDTO implements Serializable {

    @Schema(description = "업체 고유ID", example = "company-uuid-001")
    private String companyUuid;

    @Schema(description = "업체 구분 코드", example = "TYPE01")
    private String companyTypCd;

    @Schema(description = "업체 코드", example = "COMP001")
    private String companyCd;

    @Schema(description = "업체명", example = "다온시스템")
    private String companyNm;

    @Schema(description = "대표 전화번호", example = "다온시스템")
    private String mainCallNum;

    @Schema(description = "사업자번호", example = "123-45-67890")
    private String bizNum;

    @Schema(description = "법인번호", example = "")
    private String corpNum;

    @Schema(description = "대표자명", example = "")
    private String presidentNm;

    @Schema(description = "우편번호", example = "")
    private String companyZipCd;

    @Schema(description = "업체주소", example = "")
    private String companyAddr;

    @Schema(description = "업체상세주소", example = "")
    private String companyDtlAddr;

    @Schema(description = "계약 시작일자", example = "2025-01-01")
    private String contractSttDt;

    @Schema(description = "계약 종료일자", example = "2025-12-31")
    private String contractStpDt;

}
