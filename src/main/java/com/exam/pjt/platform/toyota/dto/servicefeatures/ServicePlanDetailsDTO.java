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
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ServicePlanDetailsDTO {

    @JsonProperty( value = "BasicPlanDetails" )
    private List<BasicPlanDetailsDTO> basicPlanDetails;

    @JsonProperty( value = "PremiumPlanDetails" )
    private List<PremiumPlanDetailsDTO> PremiumPlanDetails;

}
