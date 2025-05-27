package com.exam.pjt.platform.toyota.dto.servicesubscriber;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 로그인 요청 Parameter DTO
 *
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ReqSearchServiceSubscriberDTO {
    /**
    * 고객의 이름.
    */
    @JsonProperty(value = "UserId")
    private String userId;

    /**
     * 고객의 모바일 번호
     */
    @JsonProperty(value = "VehicleId")
    private String vehicleId;

}
