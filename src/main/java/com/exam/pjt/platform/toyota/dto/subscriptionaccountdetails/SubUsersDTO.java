package com.exam.pjt.platform.toyota.dto.subscriptionaccountdetails;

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
public class SubUsersDTO {

    private int subUserId; //     하위 사용자의 사용자 ID
    private String subUserFullName;
    private String subUserLoginName;
    private String subUserBirthday;
    private String subUserEmail;


}
