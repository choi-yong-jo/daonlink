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
public class ResVehicleDetailsDTO {

    @JsonProperty( value = "VehicleDetails" )
    private VehicleDetailsDTO vehicleDetails;

    @JsonProperty( value = "DeviceDetails" )
    private DeviceDetailsDTO deviceDetails;

}
