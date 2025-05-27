package com.exam.pjt.platform.toyota.dto.servicesubscriber;

import java.util.List;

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
public class ResSearchServiceSubscriberDTO {

    /**
     *
     */
    @JsonProperty(value = "ServiceSubscribers")
    private List<Object> serviceSubscribers;
    /**
     *
     */
    @JsonProperty(value = "TotalRecords")
    private String totalRecords;
    /**
     *
     */
    @JsonProperty(value = "RecordsPerPage")
    private String recordsPerPage;
    /**
     *
     */
    @JsonProperty(value = "PageCount")
    private String pageCount;
    /**
     *
     */
    @JsonProperty(value = "CurrentPage")
    private String currentPage;

}
