package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;
import java.util.Map;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "KYC 개인사업 CDD 요청")
public class ReqKycSolePropCddDTO {

    @Schema(description = "사업자등록번호", example = "UUID", required = true)
    private String business_registration_number;

    @Schema(description = "고객번호", example = "UUID")
    private String customer_number;

    @Schema(description = "고객명", example = "에이블컨설팅", required = true)
    private String customer_name;

    @Schema(description = "고객명(영문)", example = "Able Consulting", required = true)
    private String customer_name_english;

    @Schema(description = "국가코드", example = "KR", required = true)
    private String country_code;

    @Schema(description = "업종코드", example = "09", required = true)
    private String industry_code;

    @Schema(description = "사업장국내소재여부", example = "y", required = true)
    private String business_location_domestic_yn;

    @Schema(description = "사업장우편번호", example = "12345", required = true)
    private String business_location_zip;

    @Schema(description = "사업장주소", example = "서울특별시 강남구", required = true)
    private String business_location_address;

    @Schema(description = "사업장주소상세", example = "102-105", required = true)
    private String business_location_address_detail;

    @Schema(description = "사업장전화번호", example = "02-111-2222", required = true)
    private String business_location_phone_number;

    @Schema(description = "대표자", required = true)
    private List<president> president;

    @Getter
    @Setter
    public static class president {
        @Schema(description = "uuid")
        private String uuid;

        @Schema(description = "성명", example = "", required = true)
        private String name;

        @Schema(description = "성명(영문)", example = "", required = true)
        private String name_english;

        @Schema(description = "국가코드", example = "", required = true)
        private String county_code;

        @Schema(description = "생년월일", example = "9999-12-31", required = true)
        private String birth_date;

        @Schema(description = "성별코드", example = "", required = true)
        private String gender_code;

        @Schema(description = "전화번호", example = "010-1111-2222", required = true)
        private String phone_number;

        @Schema(description = "식별정보", required = true)
        private identification_Sole1 identification;

        @Getter
        @Setter
        public static class identification_Sole1 {

            @Schema(description = "ci", example = "", required = true)
            private String ci;

            @Schema(description = "금융기관코드", example = "", required = true)
            private String financial_institution_code;

            @Schema(description = "계좌번호", example = "", required = true)
            private String account_number;

        }
    }  /* end-president */

    @Schema(description = "실제소유자여부", example = "y", required = true)
    private String owner_yn;

    @Schema(description = "대리인", required = true)
    private representative representative;

    @Getter
    @Setter
    public static class representative {
        @Schema(description = "관계유형코드", example = "01", required = true)
        private String relation_type_code;

        @Schema(description = "관계유형코드기타")
        private String relation_type_code_etc;

        @Schema(description = "성명", example = "", required = true)
        private String name;

        @Schema(description = "성명(영문)", example = "", required = true)
        private String name_english;

        @Schema(description = "국가코드", example = "", required = true)
        private String county_code;

        @Schema(description = "생년월일", example = "9999-12-31", required = true)
        private String birth_date;

        @Schema(description = "성별코드", example = "", required = true)
        private String gender_code;

        @Schema(description = "우편번호", example = "12345", required = true)
        private String zip;

        @Schema(description = "주소", example = "서울특별시 강남구", required = true)
        private String address;

        @Schema(description = "주소상세", example = "102-105", required = true)
        private String address_detail;

        @Schema(description = "전화번호", example = "010-2222-3333", required = true)
        private String phone_number;

        @Schema(description = "권한확인유형코드", example = "", required = true)
        private String authority_check_type_code;

        @Schema(description = "권한확인유형코드기타")
        private String authority_check_type_code_etc;

        @Schema(description = "식별정보", required = true)
        private identification_Sole2 identification;

        @Getter
        @Setter
        public static class identification_Sole2 {

            @Schema(description = "실명번호", example = "111111-1111111", required = true)
            private String national_identification_number;

            @Schema(description = "실명번호확인유형코드", example = "", required = true)
            private String national_identification_number_check_type_code;

            @Schema(description = "실명번호확인유형코드기타", example = "", required = true)
            private String national_identification_number_check_type_code_etc;

            @Schema(description = "실명번호검증유형코드", example = "", required = true)
            private String national_identification_number_verify_type_code;

            @Schema(description = "실명번호검증유형코드기타", example = "", required = true)
            private String national_identification_number_verify_type_code_etc;

            @Schema(description = "발급일자", example = "", required = true)
            private String issue_date;

            @Schema(description = "운전면허번호", example = "11-11-111111-11", required = true)
            private String driver_license_number;

            @Schema(description = "암호일련번호", example = "", required = true)
            private String password_serial_number;

            @Schema(description = "일련번호", example = "", required = true)
            private String serial_number;

        } /* end-identification */

    } /* end-representative */
}
