package com.daon.pjt.platform.api.bo.stdrInfo.company.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@Schema(description = "변경 이력 목록", example = "")
public class CompanyChangeHistoryListDTO implements Serializable {

    @Schema(description = "이력 고유ID", example = "company-uuid-001")
    private String companyHisUuid;

    @Schema(description = "변경구분", example = "")
    private String changeTypCd;

    @Schema(description = "변경구분", example = "")
    private String changeTypNm;

    @Schema(description = "수정자", example = "")
    private String modrNm;

    @Schema(description = "수정일시", example = "")
    private LocalDateTime modiDttm;

}
