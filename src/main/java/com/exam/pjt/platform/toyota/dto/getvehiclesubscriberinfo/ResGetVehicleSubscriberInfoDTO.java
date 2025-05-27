package com.exam.pjt.platform.toyota.dto.getvehiclesubscriberinfo;

import java.util.List;

import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.GoodWillDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.MobileNetworkDetailDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.PremiumPlanDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.ResGetSubscriptionDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.ServicePlanDetailsDTO;
import com.exam.pjt.platform.toyota.dto.getsubscriptiondetails.SubscriptionDetailsDTO;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.8 가입자 및 차량정보 조회
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResGetVehicleSubscriberInfoDTO {

    @JsonProperty( value = "SubscriberDetails" )
    private SubscriberDetailsDTO subscriberDetails;

}
