package com.exam.pjt.platform.toyota.dto.getcallbacklist;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.92 콜백 목록 조회 요청
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ReqGetCallBackListDTO {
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
     * 휴대폰번호
     */
    @JsonProperty(value = "MobileNo")
    private String mobileNo;

    /**
     * 콜백 상태 ID
     * 개방 = 1,
     * 진행 중 = 2,
     * 닫기 = 3
     */
    @JsonProperty(value = "CallBackStatusId")
    private short callBackStatusId;

    //
    /**
     * 할당됨 플래그
     * 1 = 할당됨
     * 2 = 할당되지 않음
     * 3 = 모두
     */
    @JsonProperty(value = "IsAssigned")
    private short isAssigned;

    /**
     * 콜백 관리자 여부
     */
    @JsonProperty(value = "IsCallBackManager")
    private boolean isCallBackManager;

    /**
     * 카테고리 코드
     */
    @JsonProperty(value = "CategoryCode")
    private String categoryCode;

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
