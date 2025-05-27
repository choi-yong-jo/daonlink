package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 * GoodWillDetailsDTO 에서 사용
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class GoodWillDTO {

    @JsonProperty(value = "ServicePlanId")
    private String servicePlanId;

    @JsonProperty(value = "ServicePlanName")
    private String servicePlanName;

    @JsonProperty(value = "PromotionId")
    private String promotionId;

    @JsonProperty(value = "PromotionName")
    private String promotionName;

    @JsonProperty(value = "DiscountPeriod")
    private String discountPeriod;

    @JsonProperty(value = "DiscountFee")
    private String discountFee;

    @JsonProperty(value = "DiscountRate")
    private String discountRate;

    @JsonProperty(value = "AppliedMonth")
    private String appliedMonth;

    @JsonProperty(value = "GoodWillStartDate")
    private String goodWillStartDate;

    @JsonProperty(value = "GoodWillEndDate")
    private String goodWillEndDate;

}
