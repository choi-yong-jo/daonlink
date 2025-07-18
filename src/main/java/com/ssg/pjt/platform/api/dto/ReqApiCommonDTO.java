package com.ssg.pjt.platform.api.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class ReqApiCommonDTO {

    private String transactionId;

    private String apiKey;

    private String token;

}
