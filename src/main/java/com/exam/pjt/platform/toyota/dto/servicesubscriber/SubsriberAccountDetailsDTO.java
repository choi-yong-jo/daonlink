package com.exam.pjt.platform.toyota.dto.servicesubscriber;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.2 서비스 가입자 리스트 조회 응답시 사용
 * 가입자 계정 세부정보
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class SubsriberAccountDetailsDTO {
    /**
    * 계약 구매 시 제공된 고객의 전체 이름
    */
    @JsonProperty(value = "FullName")
    private String fullName;
    /**
     * 약정구매 시 부여받은 고객의 생년월일(yyyyMMdd)
     */
    @JsonProperty(value = "Birthday")
    private String birthday;
    /**
     * 가입자 휴대폰 번호
     */
    @JsonProperty(value = "SubscriberMobileNo")
    private String subscriberMobileNo;
    /**
     * 판매 차량 모델 코드
     */
    @JsonProperty(value = "SalesModelCode")
    private String salesModelCode;
    /**
     * CallCenter 상담원의 전화 내선 번호
     */
    @JsonProperty(value = "SalesModelName")
    private String salesModelName;
    /**
     * 차량 식별 번호
     */
    @JsonProperty(value = "Vin")
    private String vin;
    /**
     * 고유 내부 차량 ID
     */
    @JsonProperty(value = "VehicleId")
    private int vehicleId;
    /**
     * 고유한 내부 구독 ID
     */
    @JsonProperty(value = "SubscriptionId")
    private int subscriptionId;
    /**
     * 차량번호판번호
     */
    @JsonProperty(value = "LicensePlateNo")
    private String licensePlateNo;
    /**
     * 구독 상태 ID
     * 0=구매 예정
     * 1=대기, 2=정상, 3=닫힘, 4=보류, 5=일시 중단
     */
    @JsonProperty(value = "SubscriptionStatuId")
    private short subscriptionStatuId;
    /**
     * 서비스 상태 이름
     */
    @JsonProperty(value = "SubscriptionStatus")
    private String subscriptionStatus;
    /**
     * 구독 날짜
     */
    @JsonProperty(value = "SubscribedDate")
    private String subscribedDate;
    /**
     * 구독 생성 날짜
     */
    @JsonProperty(value = "SubscriptionCreatedDate")
    private String subscriptionCreatedDate;
    /**
     * 구독 활성화 날짜
     */
    @JsonProperty(value = "ActivationDate")
    private String activationDate;
}
