package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.dto.ReqDepositBalanceInquiryDTO;
import com.ssg.pjt.api.service.DepositBalanceService;
import com.ssg.pjt.biz.dto.ResAccountTransactionDTO;
import com.ssg.pjt.biz.dto.ResDepositBalanceInquiryDTO;
import com.ssg.pjt.biz.dto.ResDepositBalanceInquiryDataDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Slf4j
@Service
public class DepositBalanceServiceImpl implements DepositBalanceService {


    @Override
    public ResDepositBalanceInquiryDTO getDepositBalanceList(ReqDepositBalanceInquiryDTO param) {

        // 더미 데이터 생성
        List<ResDepositBalanceInquiryDataDTO> result = createMockData(param);


        return ResDepositBalanceInquiryDTO.builder()
                .successful("true")
                .resultCd(HttpStatus.OK)
                .resultMsg(HttpStatus.OK.toString())
                .data(result)
                .build();
    }

    private List<ResDepositBalanceInquiryDataDTO> createMockData(ReqDepositBalanceInquiryDTO param) {
        return Arrays.asList(
                ResDepositBalanceInquiryDataDTO.builder()
                        .bnkCd("001")
                        .accNo("00000000")
                        .acctTxday(param.getAcctTxday())
                        .currUnit("KRW")
                        .txCurBal("1500000")
                        .build(),
                ResDepositBalanceInquiryDataDTO.builder()
                        .bnkCd("001")
                        .accNo("00000001")
                        .acctTxday(param.getAcctTxday())
                        .currUnit("KRW")
                        .txCurBal("2300000")
                        .build()
        );

    }

}
