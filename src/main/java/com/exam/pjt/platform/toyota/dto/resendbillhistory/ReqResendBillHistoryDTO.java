package com.exam.pjt.platform.toyota.dto.resendbillhistory;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.90 청구서 재전송 내역 가져오기
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ReqResendBillHistoryDTO {

    /**
    * 시작일자
    */
    @JsonProperty(value = "FromDate")
    private String FromDate;

    /**
     * 종료일자
     */
    @JsonProperty(value = "ToDate")
    private String ToDate;

    /**
     * 고객 이름
     */
    @JsonProperty(value = "CustomerName")
    private String CustomerName;

    /**
     * 차량의 VIN
     */
    @JsonProperty(value = "Vin")
    private String Vin;

    /**
     * 청구 기간
     */
    @JsonProperty(value = "BillPeriod")
    private String BillPeriod;

    /**
     * 차량번호
     */
    @JsonProperty(value = "LicensePlateNo")
    private String LicensePlateNo;

    /**
     * 구독자모바일
     */
    @JsonProperty(value = "SubscriberMobile")
    private String SubscriberMobile;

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
