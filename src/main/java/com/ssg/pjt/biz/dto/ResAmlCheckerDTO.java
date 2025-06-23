package com.ssg.pjt.biz.dto;

import lombok.*;

import java.util.List;

/**
 * AML Checker API (KYC 대상 조회) DTO - 단건 조회
 */

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResAmlCheckerDTO{

    private String uuid;            // uuid
    private String bnkCd;           // 은행코드
    private String accNo;           // 계좌번호
    private String bizNo;           // 사업자번호

    private String cddRst;          // CDD 대상여부 (Y:대상, N:미대상, I:심사중, KR:KYC거래거절)
    private String redirectUrl;     // 팝업URL
    private String rextDt;          // 재이행주기일자
    private String resCd;           // 응답코드 (00:정상, 98: 입력항목오류, 99:시스템오류)
    private String resMsg;          // 응답메시지
    private String exctDt;          // KYC 입력일자

    private String popupUrl;        // 팝업 URL
    private String token;           // 토큰

    /*
    private String uuid;
    private String bnkCd;
    private String accNo;
    private String amlSt;
    private String rejectDt;
    private String releaseDt;
    */

}
