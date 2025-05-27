package com.exam.pjt.platform.toyota.dto.getcallbacklist;

import java.util.List;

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
    * 고객 통화 ID
    */
    @JsonProperty(value = "CustomerCallId")
    private int CustomerCallId;

    /**
     * 카테고리코드
     */
    @JsonProperty(value = "CategoryCode")
    private int CategoryCode;

    /**
     * 카테고리이름
     */
    @JsonProperty(value = "CategoryName")
    private int CategoryName;

    /**
     * 휴대폰번호
     */
    @JsonProperty(value = "MobileNo")
    private int MobileNo;

    /**
     * 콜백 상태 ID
     * 개방 = 1,
     * 진행 중 = 2,
     * 닫기 = 3
     */
    @JsonProperty(value = "CallBackStatusId")
    private int CallBackStatusId;

    /**
     * 콜백 상태
     * 개방 = 1,
     * 진행 중 = 2,
     * 닫기 = 3
     */
    @JsonProperty(value = "CallBackStatus")
    private int CallBackStatus;

    /**
     * 담당자 ID
     */
    @JsonProperty(value = "AssigneeId")
    private int AssigneeId;

    /**
     * 담당자이름
     */
    @JsonProperty(value = "AssigneeName")
    private String AssigneeName;

    /**
     * 콜백 날짜
     */
    @JsonProperty(value = "CallBackDate")
    private String CallBackDate;

    /**
     * 실패사유
     */
    @JsonProperty(value = "FailReason")
    private String FailReason;


}
