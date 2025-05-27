package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class PremiumPlanDetailsDTO {

    @JsonProperty(value = "ServicePlanTypeId")
    private String servicePlanTypeId;

    @JsonProperty(value = "ServicePlanType")
    private String servicePlanType;

    @JsonProperty(value = "ServicePlanId")
    private String servicePlanId;

    @JsonProperty(value = "ServicePlanName")
    private String servicePlanName;

    @JsonProperty(value = "ServiceStartDate")
    private String serviceStartDate;

    @JsonProperty(value = "IsDefault")
    private boolean isDefault;

    @JsonProperty(value = "ServicePlanFee")
    private String servicePlanFee;

    @JsonProperty(value = "PromotionId")
    private String promotionId;

    @JsonProperty(value = "PromotionName")
    private String promotionName;

    @JsonProperty(value = "PromotionDiscountFee")
    private String promotionDiscountFee;

    @JsonProperty(value = "PromotionDiscountRate")
    private String promotionDiscountRate;

    @JsonProperty(value = "PromotionPeriod")
    private String promotionPeriod;

    @JsonProperty(value = "PromotionStartDate")
    private String promotionStartDate;

    @JsonProperty(value = "PromotionEndDate")
    private String promotionEndDate;

}
