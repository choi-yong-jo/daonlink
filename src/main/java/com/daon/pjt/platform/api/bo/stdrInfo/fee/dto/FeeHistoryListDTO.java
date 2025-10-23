package com.daon.pjt.platform.api.bo.stdrInfo.fee.dto;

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
@Schema(description = "수수료 이력 목록", example = "")
public class FeeHistoryListDTO implements Serializable {

    @Schema(description = "수수료 고유ID", example = "fee-uuid-001")
    private String feeUuid;

    @Schema(description = "업체 고유ID", example = "company-uuid-001")
    private String companyUuid;

    @Schema(description = "수수료 순번", example = "1")
    private Integer feeSeq;

    @Schema(description = "수수료 구분 명", example = "")
    private String feeTypNm;

    @Schema(description = "결제수단유형명", example = "")
    private String payMethodTypNm;

    @Schema(description = "결제수단명", example = "")
    private String payMethodNm;

    @Schema(description = "수수료금액유형명", example = "")
    private String feeAmtTypNm;

    @Schema(description = "수수료 최소금액", example = "1000")
    private Long feeMinAmt;

    @Schema(description = "수수료 값", example = "2.5")
    private Double feeVal;

    @Schema(description = "수수료 시작일자", example = "2024-01-01")
    private String feeSttDt;

    @Schema(description = "수수료 종료일자", example = "2024-12-31")
    private String feeStpDt;

    @Schema(description = "변경구분", example = "")
    private String changeTypCd;

    @Schema(description = "변경구분", example = "")
    private String changeTypNm;

    @Schema(description = "수정자", example = "")
    private String modrNm;

    @Schema(description = "수정일시", example = "")
    private LocalDateTime modiDttm;
}
