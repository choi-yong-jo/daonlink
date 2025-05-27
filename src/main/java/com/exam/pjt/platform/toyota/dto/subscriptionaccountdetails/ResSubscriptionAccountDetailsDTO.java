package com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails;

import java.util.List;

import com.exam.pjt.platform.toyota.dto.servicesubscriber.ResSearchServiceSubscriberDTO;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

/**
 * 4.3.4	서비스 가입 계정 상세정보
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonNaming( value = PropertyNamingStrategies.UpperCamelCaseStrategy.class ) // 첫글자 대문자 처리
public class ResSubscriptionAccountDetailsDTO {

    private SubscriberDetailsDTO subscriberDetails;
}
