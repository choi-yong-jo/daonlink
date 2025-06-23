package com.ssg.pjt.api.service;

import com.ssg.pjt.api.dto.ReqDepositBalanceInquiryDTO;
import com.ssg.pjt.biz.dto.ResAccountTransactionDTO;
import com.ssg.pjt.biz.dto.ResDepositBalanceInquiryDTO;
import org.springframework.stereotype.Service;

@Service
public interface DepositBalanceService {

    /**
     *  통장 잔액 조회
     */
    public ResDepositBalanceInquiryDTO getDepositBalanceList(ReqDepositBalanceInquiryDTO param);
}
