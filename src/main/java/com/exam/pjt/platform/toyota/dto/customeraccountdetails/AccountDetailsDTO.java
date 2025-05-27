package com.exam.pjt.platform.toyota.dto.customeraccountdetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * CCW 고객정보 상세 응답
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class AccountDetailsDTO {
    /**
    *
    */
    @JsonProperty(value = "CustomerUserId")
    private int customerUserId;
    /**
    *
    */
    @JsonProperty(value = "VehicleId")
    private int vehicleId;
    /**
    *
    */
    @JsonProperty(value = "ExpireAt")
    private String expireAt;
    /**
    *
    */
    @JsonProperty(value = "CustomerFullName")
    private String customerFullName;
    /**
    *
    */
    @JsonProperty(value = "CustomerLoginName")
    private String customerLoginName;
    /**
     * 고객 유형 ID
     * 1 = 로컬
     * 2 = 기업
     * 3 = 외국인
     */
    @JsonProperty(value = "CustomerTypeId")
    private short customerTypeId;
    /**
    *
    */
    @JsonProperty(value = "CustomerType")
    private String customerType;
    /**
    *
    */
    @JsonProperty(value = "Email")
    private String email;
    /**
    *
    */
    @JsonProperty(value = "Birthday")
    private String birthday;
    /**
    * 성별 ID
    * 1= 남성
    * 2= ​​여성
    * 3= 기타
    */
    @JsonProperty(value = "GenderId")
    private String genderId;
    /**
    *
    */
    @JsonProperty(value = "Gender")
    private String gender;
    /**
    *
    */
    @JsonProperty(value = "IsEmailVerified")
    private boolean isEmailVerified;
    /**
    *
    */
    @JsonProperty(value = "IsDocumentVerified")
    private boolean isDocumentVerified;
    /**
    *
    */
    @JsonProperty(value = "IsActive")
    private boolean isActive;
    /**
    *
    */
    @JsonProperty(value = "IsOwner")
    private boolean isOwner;
    /**
    *
    */
    @JsonProperty(value = "IsDormancy")
    private boolean isDormancy;
    /**
    *
    */
    @JsonProperty(value = "BusinessRegNo")
    private String businessRegNo;
    /**
    *
    */
    @JsonProperty(value = "CorporationRegNo")
    private String corporationRegNo;
    /**
    *
    */
    @JsonProperty(value = "ManagerName")
    private String managerName;

    /**
    * 가입약관플래그
    */
    @JsonProperty(value = "SignUpTermsFlags")
    private SignUpTermsFlagsDTO signUpTermsFlags;
    /**
     *
     */
    @JsonProperty(value = "MobileNo")
    private int mobileNo;
}
