package com.exam.pjt.platform.toyota.dto.getvehiclesubscriberinfo;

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
public class SubscriberDetailsDTO {

    @JsonProperty( value = "SubscriptionId" )
    private String subscriptionId;

    @JsonProperty( value = "UserId" )
    private String userId;

    @JsonProperty( value = "SubscriberMobileNo" )
    private String subscriberMobileNo;

    @JsonProperty( value = "SubscriberFullName" )
    private String subscriberFullName;

    @JsonProperty( value = "SubscriberEmail" )
    private String subscriberEmail;

    @JsonProperty( value = "IsOwner" )
    private boolean isOwner;

    @JsonProperty( value = "SubscriptionTypeId" )
    private String subscriptionTypeId;

    @JsonProperty( value = "SubscriptionType" )
    private String subscriptionType;


    @JsonProperty( value = "SubscriberAddress1" )
    private String subscriberAddress1;

    @JsonProperty( value = "SubscriberAddress2" )
    private String subscriberAddress2;

    @JsonProperty( value = "ZipCode" )
    private String zipCode;



}
