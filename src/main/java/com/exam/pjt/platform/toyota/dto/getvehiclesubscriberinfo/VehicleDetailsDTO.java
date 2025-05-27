package com.exam.pjt.platform.toyota.dto.getvehiclesubscriberinfo;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * 4.3.8 가입자 및 차량정보 조회
 *
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class VehicleDetailsDTO {

    @JsonProperty( value = "Vin" )
    private String vin;

    @JsonProperty( value = "VehicleId" )
    private String vehicleId;

    @JsonProperty( value = "SalesModelCode" )
    private String salesModelCode;

    @JsonProperty( value = "SalesModelName" )
    private String salesModelName;

    @JsonProperty( value = "ModelYear" )
    private String modelYear;

    @JsonProperty( value = "LicensePlateNo" )
    private String licensePlateNo;

}
