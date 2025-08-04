package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.Date;
import java.util.List;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "KYC 개인사업 EDD 요청")
public class ReqKycSolePropEddDTO {

    @Schema(description = "사업자등록번호", example = "111-11-11111", required = true)
    private String business_registration_number;

    @Schema(description = "거래_목적_유형_코드")
    private String transaction_purpose_type_code;

    @Schema(description = "거래_목적_유형_코드_기타")
    private String transaction_purpose_type_code_etc;

    @Schema(description = "자금_출처_유형_코드", example = "01", required = true)
    private String fund_source_type_code;

    @Schema(description = "자금_출처_유형_코드_기타")
    private String fund_source_type_code_etc;

    private List<president> president ;

    @Getter
    @Setter
    public static class president {

        @Schema(description = "uuid")
        private String uuid;

        @Schema(description = "실명번호", example = "", required = true)
        private identification identification;

        @Getter
        @Setter
        public static class identification {

            @Schema(description = "ci", example = "", required = true)
            private String ci;

            @Schema(description = "금융기관코드", example = "", required = true)
            private String financial_institution_code;

            @Schema(description = "계좌번호", example = "", required = true)
            private String account_number;

            @Schema(description = "실명번호", example = "", required = true)
            private String national_identification_number;

            @Schema(description = "실명번호확인유형코드", example = "", required = true)
            private String national_identification_number_check_type_code;

            @Schema(description = "실명번호확인유형코드기타")
            private String national_identification_number_check_type_code_etc;

            @Schema(description = "실명번호검증유형코드", example = "", required = true)
            private String national_identification_number_verify_type_code;

            @Schema(description = "실명번호검증유형코드기타")
            private String national_identification_number_verify_type_code_etc;

            @Schema(description = "발급일자", example = "9999-12-31")
            private String issue_date;

            @Schema(description = "운전면허번호", example = "11-11-111111-11")
            private String driver_license_number;

            @Schema(description = "암호일련번호")
            private String password_serial_number;

            @Schema(description = "일련번호")
            private String serial_number;

        } /* end-identification */

    }  /* end-president */
}
