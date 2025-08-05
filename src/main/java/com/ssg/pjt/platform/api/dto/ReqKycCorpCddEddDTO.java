package com.ssg.pjt.platform.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

import java.util.List;


@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Schema(description = "KYC 법인 CDD,EDD 요청")
public class ReqKycCorpCddEddDTO {

    @Schema(description = "사업자등록번호", example = "111-11-11111", required = true)
    private String business_registration_number;

    @Schema(description = "고객번호", example = "UUID")
    private String customer_number;

    @Schema(description = "고객명", example = "에이블컨설팅", required = true)
    private String customer_name;

    @Schema(description = "고객명(영문)", example = "Able Consulting", required = true)
    private String customer_name_english;

    @Schema(description = "국가코드", example = "KR", required = true)
    private String country_code;

    @Schema(description = "법인유형코드", example = "", required = true)
    private String corporation_type_code;

    @Schema(description = "법인등록번호")
    private String corporate_registration_number;

    @Schema(description = "업종코드", example = "09", required = true)
    private String industry_code;

    @Schema(description = "본점_우편번호", example = "09", required = true)
    private String head_office_zip;

    @Schema(description = "본점_주소", example = "09", required = true)
    private String head_office_address;

    @Schema(description = "본점_주소_상세", example = "09", required = true)
    private String head_office_address_detail;

    @Schema(description = "본점_전화_번호", example = "09", required = true)
    private String head_office_phone_number;

    @Schema(description = "사업장국내소재여부", example = "y", required = true)
    private String business_location_domestic_yn;

    @Schema(description = "사업장우편번호", example = "12345", required = true)
    private String business_location_zip;

    @Schema(description = "사업장주소", example = "서울특별시 강남구", required = true)
    private String business_location_address;

    @Schema(description = "사업장주소상세", example = "102-105")
    private String business_location_address_detail;

    @Schema(description = "사업장전화번호", example = "02-111-2222", required = true)
    private String business_location_phone_number;

    @Schema(description = "식별정보", required = true)
    private identification1 identification;

    @Getter
    @Setter
    public static class identification1 {
        @Schema(description = "실명번호확인유형코드", example = "", required = true)
        private String national_identification_number_check_type_code;

        @Schema(description = "실명번호확인유형코드기타")
        private String national_identification_number_check_type_code_etc;

        @Schema(description = "실명번호검증유형코드", example = "", required = true)
        private String national_identification_number_verify_type_code;

        @Schema(description = "실명번호검증유형코드기타")
        private String national_identification_number_verify_type_code_etc;

    }  /* end-identification */

    @Schema(description = "비영리법인정보", required = true)
    private non_profit non_profit;

    @Getter
    @Setter
    public static class non_profit {
        @Schema(description = "실명번호확인유형코드", example = "", required = true)
        private String establishment_purpose_code;

        @Schema(description = "실명번호확인유형코드기타")
        private String establishment_purpose_code_etc;

        @Schema(description = "실명번호검증유형코드", example = "", required = true)
        private String establishment_purpose_verify_type_code;

        @Schema(description = "실명번호검증유형코드기타")
        private String establishment_purpose_verify_type_code_etc;


    }  /* end-non_profit */

    @Schema(description = "의견")
    private String opinion;

    @Schema(description = "대표자", required = true)
    private List<president_corp> president;

    @Getter
    @Setter
    public static class president_corp {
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

        @Schema(description = "전화번호", example = "", required = true)
        private String phone_number;

    }  /* end-president_corp */


    @Schema(description = "실제소유자유형", required = true)
    private owner_type owner_type;

    @Getter
    @Setter
    public static class owner_type {

        @Schema(description = "실제소유자_확인_생략_여부", example = "", required = true)
        private String owner_check_omit_yn;

        @Schema(description = "실제소유자_확인_생략_유형_코드")
        private String owner_check_omit_type_code;

        @Schema(description = "실제소유자_확인_생략_유형_코드_기타")
        private String owner_check_omit_type_code_etc;

        @Schema(description = "실제소유자_유형_코드")
        private String owner_type_code;

        @Schema(description = "실제소유자_확인_유형_코드")
        private String owner_check_type_code;

        @Schema(description = "실제소유자_확인_유형_코드_기타")
        private String owner_check_type_code_etc;

        @Schema(description = "작성자_기관_명")
        private String author_organization_name;

        @Schema(description = "작성자_직책")
        private String author_position;

        @Schema(description = "작성자_명")
        private String author_name;

    }  /* end-owner_type */

    @Schema(description = "실제소유자", required = true)
    private List<owner> owner;

    @Getter
    @Setter
    public static class owner {

        @Schema(description = "성명", example = "", required = true)
        private String name;

        @Schema(description = "성명_영문", example = "", required = true)
        private String name_english;

        @Schema(description = "국가_코드", example = "", required = true)
        private String country_code;

        @Schema(description = "생년월일", example = "", required = true)
        private String birth_date;

        @Schema(description = "성별코드", example = "", required = true)
        private String gender_code;

        @Schema(description = "지분율")
        private String shareholding_ratio;

    }  /* end-owner */

    @Schema(description = "실제소유자_의견", example = "y", required = true)
    private String owner_opinion;


    @Schema(description = "대리인", required = true)
    private representative representative;

    @Getter
    @Setter
    public static class representative {

        @Schema(description = "관계유형코드", example = "", required = true)
        private String relation_type_code;

        @Schema(description = "관계_유형_코드_기타", example = "", required = true)
        private String relation_type_code_etc;

        @Schema(description = "성명", example = "", required = true)
        private String name;

        @Schema(description = "성명_영문", example = "", required = true)
        private String name_english;

        @Schema(description = "국가_코드", example = "", required = true)
        private String county_code;

        @Schema(description = "생년월일", example = "", required = true)
        private String birth_date;

        @Schema(description = "성별_코드", example = "", required = true)
        private String gender_code;

        @Schema(description = "우편번호", example = "", required = true)
        private String zip;

        @Schema(description = "주소", example = "", required = true)
        private String address;

        @Schema(description = "주소_상세", example = "", required = true)
        private String address_detail;

        @Schema(description = "전화_번호", example = "", required = true)
        private String phone_number;

        @Schema(description = "권한_확인_유형_코드", example = "", required = true)
        private String authority_check_type_code;

        @Schema(description = "권한_확인_유형_코드_기타", example = "", required = true)
        private String authority_check_type_code_etc;


        @Schema(description = "식별정보", required = true)
        private identification2 identification;


        @Getter
        @Setter
        public static class identification2 {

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

            @Schema(description = "운전면허번호", example = "", required = true)
            private String driver_license_number;

            @Schema(description = "암호_일련번호", example = "", required = true)
            private String password_serial_number;

            @Schema(description = "일련번호", example = "", required = true)
            private String serial_number;

        } /* end-identification */

    }  /* end-representative */


    @Schema(description = "거래목적유형코드", example = "", required = true)
    private String transaction_purpose_type_code;

    @Schema(description = "거래목적유형코드기타", example = "", required = true)
    private String transaction_purpose_type_code_etc;

    @Schema(description = "자금출처유형코드", example = "", required = true)
    private String fund_source_type_code;

    @Schema(description = "자금출처유형코드기타", example = "", required = true)
    private String fund_source_type_code_etc;

    @Schema(description = "설립일자", example = "", required = true)
    private String establishment_date;

    @Schema(description = "홈페이지", example = "", required = true)
    private String homepage;

    @Schema(description = "영리법인EDD", required = true)
    private profit_edd profit_edd;

    @Getter
    @Setter
    public static class profit_edd {

        @Schema(description = "거래소유형코드", example = "", required = true)
        private String exchange_type_code;

        @Schema(description = "서비스", example = "", required = true)
        private String service;

        @Schema(description = "고객", example = "", required = true)
        private String customer;

        @Schema(description = "공급자", example = "", required = true)
        private String supplier;

        @Schema(description = "임직원수", example = "", required = true)
        private String employee_count;

        @Schema(description = "예상월매출", example = "", required = true)
        private String expected_monthly_sales;

    } /* end-profit_edd */

    @Schema(description = "영리법인EDD", required = true)
    private non_profit_edd non_profit_edd;

    @Getter
    @Setter
    public static class non_profit_edd {

        @Schema(description = "활동국가", example = "", required = true)
        private String operating_countries;

        @Schema(description = "전체인원", example = "", required = true)
        private String total_members;

        @Schema(description = "기부자", example = "", required = true)
        private String donors;

        @Schema(description = "수혜자", example = "", required = true)
        private String eneficiaries;

        @Schema(description = "제휴단체", example = "", required = true)
        private String partner_organization;


    } /* end-non_profit_edd */

}
