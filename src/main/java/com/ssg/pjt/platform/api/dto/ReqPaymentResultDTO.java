package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqPaymentResultDTO extends ReqApiCommonDTO{

    @Schema(description = "파트너요청시스템코드", example = "3", required = true)
    private String reqCode;

    @Schema(description = "파트너요청시스템거래번호", example = "3000002", required = true)
    private String reqSeq;


}
