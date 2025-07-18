package com.ssg.pjt.platform.api.service;

import com.ssg.pjt.platform.api.dto.ReqAccountTransactionDTO;
import com.ssg.pjt.biz.dto.ResAccountTransactionDTO;
import org.springframework.stereotype.Service;

@Service
public interface AccountTransactionService {

    /**
     *  통장입출금 내역
     */
    public ResAccountTransactionDTO getAccountTransactionList(ReqAccountTransactionDTO param);


}
