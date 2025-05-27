package com.exam.pjt.platform.toyota.dto.servicefeatures;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.7 서비스 기능 목록 조회
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResServiceFeaturesDTO {

    @JsonProperty(value = "ServicePlanDetails")
    private ServicePlanDetailsDTO servicePlanDetails;

}
