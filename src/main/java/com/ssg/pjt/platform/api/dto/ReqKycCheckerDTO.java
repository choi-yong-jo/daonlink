package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.*;

/**
 * AML Checker API (KYC 대상 조회)
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class ReqKycCheckerDTO extends ReqApiCommonDTO{

    @Schema(description = "은행 코드", example = "04")
    @NotNull(message = "은행 코드는 필수입니다")
    private String bankCode;

    @Schema(description = "계좌 번호", example = "11291045683748")
    @NotNull(message = "계좌 번호는 필수입니다")
    private String accountNo;

    @Schema(description = "사업자 번호", example = "0007800000")
    private String corpNo;

}
