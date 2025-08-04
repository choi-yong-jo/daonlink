package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "KYC 개인 EDD 요청")
public class ReqKycIndivEddDTO {

    @Schema(description = "테스트_caseType", example = "2", required = true)
    private String caseType;

    @Schema(description = "거래_목적_유형_코드", example = "01", required = true)
    private String transaction_purpose_type_code;

    @Schema(description = "거래_목적_유형_코드_기타", example = "", required = true)
    private String transaction_purpose_type_code_etc;

    @Schema(description = "자금_출처_유형_코드", example = "01", required = true)
    private String fund_source_type_code;

    @Schema(description = "자금_출처_유형_코드_기타", example = "", required = true)
    private String fund_source_type_code_etc;

    private identIndvEdd identification;

    @Getter
    @Setter
    public static class identIndvEdd {

        @Schema(description = "실명번호", example = "", required = true)
        private String national_identification_number;

        @Schema(description = "실명번호_확인_유형_코드", example = "", required = true)
        private String national_identification_number_check_type_code;

        @Schema(description = "실명번호_확인_유형_코드_기타", example = "", required = true)
        private String national_identification_number_check_type_code_etc;

        @Schema(description = "실명번호_검증_유형_코드", example = "", required = true)
        private String national_identification_number_verify_type_code;

        @Schema(description = "실명번호_확인_유형_코드_기타", example = "", required = true)
        private String national_identification_number_verify_type_code_etc;

        @Schema(description = "발급_일자", example = "", required = true)
        private String issue_date;

        @Schema(description = "운전면허_번호", example = "", required = true)
        private String driver_license_number;

        @Schema(description = "암호_일련번호", example = "", required = true)
        private String password_serial_number;

        @Schema(description = "일련번호", example = "", required = true)
        private String serial_number;

    }
}
