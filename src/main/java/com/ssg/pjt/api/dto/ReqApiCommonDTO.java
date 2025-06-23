package com.ssg.pjt.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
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
