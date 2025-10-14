package com.daon.pjt.platform.api.sample.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * ResSampleDTO.java
 * Sample 응답용 DTO
 *
 *
 * @author 김윤섭
 * @since 2025-07-22
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-22	김윤섭				최초 작성
 * </pre>
 */
@Setter
@Getter
@Builder
public class ResSampleDTO {
    @JsonProperty( value = "SampleId")
    private String sampleId; /* Sample ID */
}
