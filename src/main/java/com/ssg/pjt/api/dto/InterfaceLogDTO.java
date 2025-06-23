package com.ssg.pjt.api.dto;

import lombok.*;

import java.util.Date;
import java.util.Map;

/**
 * Log DTO
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class InterfaceLogDTO {
    private String apiLogUuid;       //
    private String transactionId;        //
    private String apiTypCd;        //
    private String url;        //
    private String userAgent;        //
    private String accessTypCd;        //
    private Date rqstDttm;        //
    private String rqstHdrVal;        //
    private String rqstPayload;        //
    private Date rspsDttm;        //
    private String rspsHdrVal;        //
    private String rspsPayload;        //

    private String rsltCd;        //
    private String rsltMsg;        //
    private String crtrUuid;        //
    private Date crtrDttm;        //
    private String modrUuid;        //
    private Date modrDttm;        //
}
