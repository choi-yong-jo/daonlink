package com.exam.pjt.platform.toyota.dto.servicesubscriber;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.2 서비스 가입자 리스트 조회 응답시 사용
 * 고객 계정 세부정보 목록
 * 가입자 계정 세부정보 목록
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ServiceSubscribersDTO {

    /**
    * 고객 계정 세부정보 목록
    */
    @JsonProperty(value = "CustomerAccountDetails")
    private List<CustomerAccountDetailsDTO> customerAccountDetails;
    /**
     * 가입자 계정 세부정보 목록
     */
    @JsonProperty(value = "SubsriberAccountDetails")
    private List<SubsriberAccountDetailsDTO> subsriberAccountDetails;
}
