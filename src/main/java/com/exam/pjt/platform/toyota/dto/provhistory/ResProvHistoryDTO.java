package com.exam.pjt.platform.toyota.dto.provhistory;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 *	4.3.91 프로비저닝 기록 가져오기 응답
 *
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class ResProvHistoryDTO {

    @JsonProperty(value = "ProvHistory")
    private List<ProvHistoryDTO> provHistory;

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

    /**
     * 페이지 갯수
     */
    @JsonProperty(value = "PageCount")
    private int pageCount;

    /**
     * 검색 매개변수를 기반으로 데이터베이스에서 사용 가능한 총 레코드
     */
    @JsonProperty(value = "TotalRecords")
    private int totalRecords;
}
