package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqAmlSettlementHoldDTO extends ReqApiCommonDTO{

    @Schema(description = "날짜From", example = "20250101000000", required = true)
    private String fromDt;

    @Schema(description = "날짜To", example = "20250616235959", required = true)
    private String toDt;
}
