package com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails;
/**
 * 4.3.4	서비스 가입 계정 상세정보
 *
 */

import java.util.List;

import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@ToString
@JsonNaming( value = PropertyNamingStrategies.UpperCamelCaseStrategy.class ) // 첫글자 대문자 처리
public class SubscriberDetailsDTO {

    private int vehicleId;
    private int subscriptionId;
    private String licensePlateNo;
    private String subscriberName;
    private String subscriberMobileNo;
    private String subscriberBirthday;
    private String subscriberAddress1;
    private String subscriberAddress2;
    private String zipCode;
    private short subscriptionType;
    private String subscriptionTypeId;
    private String insuranceName;
    private String insuranceExpiryDate;
    private String emergencyContactNo1;
    private String emergencyContactNo2;
    private List<SubUsersDTO> subUsers;

}
