package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.6	가입신청서 상세 정보 가져오기
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class GoodWillDetailsDTO {

    @JsonProperty(value = "GoodWillId")
    private String goodWillId;

    @JsonProperty(value = "GoodWillApplyDate")
    private String goodWillApplyDate;

    @JsonProperty(value = "GoodWillProviderId")
    private String goodWillProviderId;

    @JsonProperty(value = "GoodWillProviderName")
    private String goodWillProviderName;

    @JsonProperty(value = "GoodWillReason")
    private String goodWillReason;

    @JsonProperty(value = "GoodWill")
    private List<GoodWillDTO> goodWill;

}
