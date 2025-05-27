package com.exam.pjt.platform.toyota.dto.vehicledetail;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.5 차량 상세 정보 조회
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class VehicleDetailsDTO {
    @JsonProperty( value = "VehicleId" )
    private int vehicleId;

    @JsonProperty( value = "SalesModelCode" )
    private String salesModelCode;

    @JsonProperty( value = "SalesModelName" )
    private String salesModelName;

    @JsonProperty( value = "Vin" )
    private String vin;

    @JsonProperty( value = "TrimCode" )
    private String trimCode;

    @JsonProperty( value = "TrimTop" )
    private String trimTop;

    @JsonProperty( value = "ExteriorColorCode" )
    private String exteriorColorCode;

    @JsonProperty( value = "ExteriorColorName" )
    private String exteriorColorName;

    @JsonProperty( value = "LicensePlateNo" )
    private String licensePlateNo;

    @JsonProperty( value = "SignOffDate" )
    private String signOffDate;

    @JsonProperty( value = "DeliveryDate" )
    private String deliveryDate;

    @JsonProperty( value = "SalesDate" )
    private String salesDate;

    @JsonProperty( value = "CurrentMileage" )
    private double currentMileage;

    @JsonProperty( value = "DealerCode" )
    private String dealerCode;

    @JsonProperty( value = "DealerName" )
    private String dealerName;

    @JsonProperty( value = "DealerMobileNo" )
    private String dealerMobileNo;

    @JsonProperty( value = "DealerEmployeeCode" )
    private String dealerEmployeeCode;

    @JsonProperty( value = "DealerEmployeeName" )
    private String dealerEmployeeName;

    @JsonProperty( value = "DealerEmpMobileNo" )
    private String dealerEmpMobileNo;

    @JsonProperty( value = "IsManualHVAC" )
    private boolean isManualHVAC;

    @JsonProperty( value = "IsSmartKey" )
    private boolean isSmartKey;


}
