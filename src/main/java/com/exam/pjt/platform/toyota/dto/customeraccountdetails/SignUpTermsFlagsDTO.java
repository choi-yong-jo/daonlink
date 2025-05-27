package com.exam.pjt.platform.toyota.dto.customeraccountdetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 4.3.3 고객정보 상세
 * 가입약관플래그
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SignUpTermsFlagsDTO {

    /**
    * 개인정보 이용약관 마케팅
    */
    @JsonProperty(value = "PersonalInfoAccessTerms")
    private boolean personalInfoAccessTerms;
    /**
     * 개인정보 위탁약관
     */
    @JsonProperty(value = "PersonalInfoMarketingTerms")
    private boolean personalInfoMarketingTerms;
    /**
     * 고객 웹사이트 사용 시 이용약관
     */
    @JsonProperty(value = "PersonalInfoConsignmentTerms")
    private boolean personalInfoConsignmentTerms;
}
