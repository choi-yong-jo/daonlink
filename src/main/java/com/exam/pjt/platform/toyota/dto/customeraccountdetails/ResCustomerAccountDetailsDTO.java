package com.exam.pjt.platform.toyota.dto.customeraccountdetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 고객정보 상세 응답
 *
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResCustomerAccountDetailsDTO {

    /**
    * 고객정보 상세
    */
    @JsonProperty(value = "AccountDetails")
    private AccountDetailsDTO accountDetails;

}
