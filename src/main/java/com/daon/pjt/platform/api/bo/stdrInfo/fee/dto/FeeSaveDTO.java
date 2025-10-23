package com.daon.pjt.platform.api.bo.stdrInfo.fee.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.io.Serializable;

@Setter
@Getter
@ToString
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FeeSaveDTO implements Serializable {

    @Schema(description = "Flag", example = "")
    @JsonProperty(value = "_rowStatus")
    private String flag;

    @Schema(description = "수수료 고유ID", example = "fee-uuid-001")
    private String feeUuid;

    @NotBlank(message = "E9100,업체 고유ID")
    @Schema(description = "업체 고유ID", example = "company-uuid-001")
    private String companyUuid;

    @Schema(description = "수수료 순번", example = "1")
    private Integer feeSeq;

    @Schema(description = "수수료 그룹 코드", example = "FEE_GRP_01")
    private String feeGrpCd;

    @Schema(description = "수수료 유형 코드", example = "FEE_TYP_01")
    private String feeTypCd;

    @Schema(description = "결제수단유형코드", example = "PAY_METHOD_TYP_01")
    private String payMethodTypCd;

    @Schema(description = "결제수단코드", example = "PAY_METHOD_01")
    private String payMethodCd;

    @Schema(description = "수수료금액유형코드", example = "FEE_AMT_TYP_01")
    private String feeAmtTypCd;

    @Schema(description = "수수료 최소금액", example = "1000")
    private Long feeMinAmt;

    @Schema(description = "수수료 값", example = "2.5")
    private Double feeVal;

    @NotBlank(message = "E9100,수수료 시작일자")
    @Schema(description = "수수료 시작일자", example = "2024-01-01")
    private String feeSttDt;

    @Schema(description = "수수료 종료일자", example = "2024-12-31")
    private String feeStpDt;

}
