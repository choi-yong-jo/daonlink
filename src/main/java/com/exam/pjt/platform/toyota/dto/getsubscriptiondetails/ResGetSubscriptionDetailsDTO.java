package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6 가입신청서 상세 정보 가져오기
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResGetSubscriptionDetailsDTO {

    @JsonProperty( value = "SubscriptionDetails" )
    private SubscriptionDetailsDTO subscriptionDetails;

    @JsonProperty( value = "ServicePlanDetails" )
    private ServicePlanDetailsDTO servicePlanDetails;

    @JsonProperty( value = "PremiumPlanDetails" )
    private List<PremiumPlanDetailsDTO> alPremiumPlanDetails;

    @JsonProperty( value = "GoodWillDetails" )
    private GoodWillDetailsDTO goodWillDetails;

    @JsonProperty( value = "MobileNetworkDetail" )
    private MobileNetworkDetailDTO mobileNetworkDetail;

}
