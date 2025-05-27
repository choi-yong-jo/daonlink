package com.exam.pjt.platform.toyota.dto.servicefeatures;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.7 서비스 기능 목록 조회
 * BasicPlanDetails 사용
 * PremiumPlanDetails 사용
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ServiceFeaturesDTO {

    @JsonProperty( value = "ServiceFeatureId" )
    private String serviceFeatureId;

    @JsonProperty( value = "ServiceFeatureName" )
    private String serviceFeatureName;

}
