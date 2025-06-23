package com.ssg.pjt.biz.dto;

import lombok.*;
import org.springframework.http.HttpStatus;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResDepositBalanceInquiryDTO<T> {

    private HttpStatus resultCd;
    private String resultMsg;
    private String successful;
    private T data;

}
