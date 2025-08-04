package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "PG-개인-CDD 수행")
public class ReqKycIndivCddDTO {

    @Schema(description = "고객번호", example = "UUID", required = true)
    private String customer_number;

    @Schema(description = "고객명", example = "신세계", required = true)
    private String customer_name;

    @Schema(description = "고객명(영문)", example = "SEGAE SHIN", required = true)
    private String customer_name_english;

    @Schema(description = "국가코드", example = "KR", required = true)
    private String county_code;

    @Schema(description = "생년월일", example = "9999-12-31", required = true)
    private String birth_date;

    @Schema(description = "성별코드", example = "", required = true)
    private String gender_code;

    @Schema(description = "직업코드", example = "11", required = true)
    private String job_code;

    @Schema(description = "업종코드", example = "09", required = true)
    private String industry_code;

    @Schema(description = "우편번호", example = "12345", required = true)
    private String zip;

    @Schema(description = "주소", example = "서울특별시 강남구", required = true)
    private String address;

    @Schema(description = "주소상세", example = "120-105", required = true)
    private String address_detail;

    @Schema(description = "전화번호", example = "010-1111-2222", required = true)
    private String phone_number;

    private identIndvCdd identification;

    @Schema(description = "실제소유자여부", example = "", required = true)
    private String owner_yn;

    @Getter
    @Setter
    public static class identIndvCdd {
        private String ci;

        private String financial_institution_code;

        private String account_number;
    } /* end-identification */
}
