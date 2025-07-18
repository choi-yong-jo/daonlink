package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqAmlQueryResponseDTO extends ReqApiCommonDTO{

    @Schema(description = "은행코드", example = "020", required = true)
    private String bnkCd;

    @Schema(description = "계좌번호", example = "110456784596", required = true)
    private String accNo;

    @Schema(description = "고객사코드", example = "10099", required = true)
    private String bizNo;

    @Schema(description = "날짜From", example = "20250101000000", required = true)
    private String fromDt;

    @Schema(description = "날짜To", example = "20250616235959", required = true)
    private String toDt;


}
