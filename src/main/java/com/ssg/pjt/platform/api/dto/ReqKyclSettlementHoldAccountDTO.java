package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ReqKyclSettlementHoldAccountDTO extends ReqApiCommonDTO{

    @Schema(description = "은행코드", example = "011", required = true)
    private String bankCode;

    @Schema(description = "계좌번호", example = "0000000000000", required = true)
    private String accountNo;

    @Schema(description = "CI번호", example = "0000000000000", required = true)
    private String ciNo;

    @Schema(description = "사업자번호", example = "0000000000", required = true)
    private String corpNo;
}
