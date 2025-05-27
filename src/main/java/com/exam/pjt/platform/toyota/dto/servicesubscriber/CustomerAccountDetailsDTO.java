package com.exam.pjt.platform.toyota.dto.servicesubscriber;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.2 서비스 가입자 리스트 조회 응답시 사용
 * 고객 계정 세부정보
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class CustomerAccountDetailsDTO {
    @JsonProperty(value = "CustomerUserId")
    private int customerUserId;

    @JsonProperty(value = "CustomerFullName")
    private String customerFullName;

    @JsonProperty(value = "CustomerLoginName")
    private String customerLoginName;

    @JsonProperty(value = "CustomerBirthday")
    private String customerBirthday;

    @JsonProperty(value = "IsOwner")
    private boolean isOwner;
}
