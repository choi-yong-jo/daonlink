package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ServicePlanDetailsDTO {

    @JsonProperty(value = "MonthlyFee")
    private String monthlyFee;

    @JsonProperty(value = "MonthlyDiscountFee")
    private String monthlyDiscountFee;

    @JsonProperty(value = "MonthlyFeeToPay")
    private String monthlyFeeToPay;

    @JsonProperty(value = "ProjectCode")
    private String projectCode;

    @JsonProperty(value = "BasicPlanDetails")
    private List<BasicPlanDetailsDTO> basicPlanDetails;

}
