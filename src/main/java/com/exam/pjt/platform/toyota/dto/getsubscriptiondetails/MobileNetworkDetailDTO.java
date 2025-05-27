package com.exam.pjt.platform.toyota.dto.getsubscriptiondetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class MobileNetworkDetailDTO {

    @JsonProperty(value = "DCMSerialNo")
    private String dCMSerialNo;

    @JsonProperty(value = "IMEI")
    private String iMEI;

    @JsonProperty(value = "MSIN")
    private String mSIN;

    @JsonProperty(value = "ICCID")
    private String iCCID;

    @JsonProperty(value = "NetworkServiceStatusId")
    private String networkServiceStatusId;

    @JsonProperty(value = "NetworkServiceStatus")
    private String networkServiceStatus;

    @JsonProperty(value = "NetworkOpenDate")
    private String networkOpenDate;

    @JsonProperty(value = "NetworkContractNo")
    private String networkContractNo;


}
