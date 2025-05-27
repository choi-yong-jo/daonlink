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
public class DeviceDetailsDTO {

    @JsonProperty( value = "DCMSerialNo" )
    private String dCMSerialNo;

    @JsonProperty( value = "IMEI" )
    private String iMEI;

    @JsonProperty( value = "ICCID" )
    private String iCCID;

    @JsonProperty( value = "MSIN" )
    private String mSIN;

    @JsonProperty( value = "NetworkStatus" )
    private short networkStatus;

    @JsonProperty( value = "NetworkStatusName" )
    private String networkStatusName;

    @JsonProperty( value = "NetworkActivatedDate" )
    private String networkActivatedDate;

    @JsonProperty( value = "NetworkContractNo" )
    private long networkContractNo;

    @JsonProperty( value = "SoftwareVer" )
    private String softwareVer;

    @JsonProperty( value = "LastUpdatedDate" )
    private String lastUpdatedDate;


}
