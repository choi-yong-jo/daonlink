package com.ssg.pjt.platform.api.service.impl;

import com.ssg.pjt.platform.api.dto.ReqAccountTransactionDTO;
import com.ssg.pjt.platform.api.service.AccountTransactionService;
import com.ssg.pjt.biz.dto.ResAccountTransactionDTO;
import com.ssg.pjt.biz.dto.ResAccountTransactionDataDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AccountTransactionMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 *  통장 입출금 내역 조회 요청
 */
@Slf4j
@Service
public class AccountTransactionServiceImpl implements AccountTransactionService {

    @Autowired
    AccountTransactionMapper amlAccountTransactionMapper;

    @Override
    public ResAccountTransactionDTO getAccountTransactionList(ReqAccountTransactionDTO param) {

        Map<String, Object> pMap = new HashMap<>();

        pMap.put("partnerSCode", param.getPartnerSCode());
        pMap.put("acctTxday", param.getAcctTxday());

        log.info("통장 입출금 내역 조회 파라미터: {}", pMap);

        List<ResAccountTransactionDataDTO> trnResult = amlAccountTransactionMapper.selectAccountTransaction(pMap);

        return ResAccountTransactionDTO.builder()
                .successful("true")
                .resultCd(HttpStatus.OK)
                .resultMsg(HttpStatus.OK.toString())
                .data(trnResult)
                .build();
    }
}
