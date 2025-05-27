package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 * ServicePlanDetailsDTO 에서 사용
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class BasicPlanDetailsDTO {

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

    @JsonProperty(value = "ServiceEndDate")
    private String serviceEndDate;

    @JsonProperty(value = "ServicePlanFee")
    private String servicePlanFee;

    @JsonProperty(value = "ServiceAppliedStartDate")
    private String serviceAppliedStartDate;

    @JsonProperty(value = "ServiceAppliedEndDate")
    private String serviceAppliedEndDate;

    @JsonProperty(value = "IsDefault")
    private boolean isDefault;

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
