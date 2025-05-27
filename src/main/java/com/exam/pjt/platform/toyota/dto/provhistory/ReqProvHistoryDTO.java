package com.exam.pjt.platform.toyota.dto.provhistory;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 *	4.3.91 프로비저닝 기록 가져오기 요청
 *
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ReqProvHistoryDTO {
    /**
    * 시작일자
    */
    @JsonProperty(value = "FromDate")
    private String fromDate;

    /**
    * 종료일자
    */
    @JsonProperty(value = "ToDate")
    private String toDate;

    /**
     * 차량의 VIN
     */
    @JsonProperty( value = "Vin" )
    private String vin;

    /**
     * 청구 기간
     */
    @JsonProperty( value = "BillPeriod" )
    private String billPeriod;

    /**
     * 차량번호
     */
    @JsonProperty( value = "LicensePlateNo" )
    private String licensePlateNo;

    /**
     * 구독자모바일
     */
    @JsonProperty( value = "SubscriberMobile" )
    private String subscriberMobile;

    /**
     * 현재 페이지
     */
    @JsonProperty(value = "CurrentPage")
    private int currentPage;

    /**
     * 페이지 블럭
     */
    @JsonProperty(value = "RecordsPerPage")
    private int recordsPerPage;


}
