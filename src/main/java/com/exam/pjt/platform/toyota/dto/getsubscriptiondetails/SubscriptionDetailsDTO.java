package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SubscriptionDetailsDTO {

    @JsonProperty(value = "SubscriptionId")
    private String subscriptionId;

    @JsonProperty(value = "SubscriptionStatusId")
    private String subscriptionStatusId;

    @JsonProperty(value = "SubscriptionStatus")
    private String subscriptionStatus;

    @JsonProperty(value = "SubscribedDate")
    private String subscribedDate;

    @JsonProperty(value = "SubscriptionCreatedDate")
    private String subscriptionCreatedDate;

    @JsonProperty(value = "ActivationDate")
    private String activationDate;

}
