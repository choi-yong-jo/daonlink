package com.exam.pjt.platform.toyota.dto.provhistory;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.92 콜백 목록 조회 응답
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ProvHistoryDTO {

    /**
    * 프로비저닝 ID
    */
    @JsonProperty(value = "ProvisioningId")
    private long ProvisioningId;

    /**
     * 차량의 VIN
     */
    @JsonProperty(value = "VIN")
    private String VIN;

    /**
     * 보낸 시간
     */
    @JsonProperty(value = "SentTime")
    private String SentTime;

    /**
     * 내용 보내기
     */
    @JsonProperty(value = "SendContent")
    private String SendContent;

    /**
     * 수신시간
     */
    @JsonProperty(value = "ReceiveTime")
    private int ReceiveTime;

}
