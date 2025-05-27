package com.exam.pjt.platform.toyota.dto.servicefeatures;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.7 서비스 기능 목록 조회
 * ServicePlanDetails 사용
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class PremiumPlanDetailsDTO {

    @JsonProperty( value = "ServicePlanId" )
    private String servicePlanId;

    @JsonProperty( value = "ServicePlanName" )
    private String servicePlanName;

    @JsonProperty( value = "AppliedStatus" )
    private String appliedStatus;

    @JsonProperty( value = "ExpiryDate" )
    private String expiryDate;

    @JsonProperty( value = "ServiceFeatures" )
    private List<ServiceFeaturesDTO> serviceFeatures;
}
