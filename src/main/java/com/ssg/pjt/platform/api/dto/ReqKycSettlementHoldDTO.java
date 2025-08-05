package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ReqKycSettlementHoldDTO extends ReqApiCommonDTO{

    @Schema(description = "날짜From", example = "20250101000000", required = true)
    private String startDate;

    @Schema(description = "날짜To", example = "20250616235959", required = true)
    private String endDate;

}
