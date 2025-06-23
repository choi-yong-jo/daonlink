package com.ssg.pjt.biz.dto;

import lombok.*;
import org.springframework.http.HttpStatus;


import java.util.List;

/**
 * AML Checker API (KYC 대상 조회) DTO - 리스트 조회
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResAmlCheckerListDTO {

//    private String resultCd;
    private HttpStatus resultCd;
    private String resultMsg;
    private List<ResAmlCheckerDTO> data;

}
