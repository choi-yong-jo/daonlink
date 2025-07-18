package com.ssg.pjt.platform.api.controller;

import com.ssg.pjt.platform.api.dto.ReqAccountTransactionDTO;
import com.ssg.pjt.platform.api.service.AccountTransactionService;
import com.ssg.pjt.biz.dto.ResAccountTransactionDTO;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Slf4j
@RestController
@RequestMapping(value = "/api/if/aml")
public class AccountTransactionController {

    @Autowired
    AccountTransactionService accountTransactionService;

    /**
     * 통장 입출금 내역 조회 요청
     */
    @Operation(summary = "[통장 입출금 내역]")
    @PostMapping("/accountTransaction")
    public ResponseEntity<ResAccountTransactionDTO> accountTransaction(@RequestBody ReqAccountTransactionDTO parm) throws Exception{

        log.info("통장 입출금 내역 조회 요청: {}", parm);

        ResAccountTransactionDTO response = accountTransactionService.getAccountTransactionList(parm);

        log.info("통장 입출금 내역 결과: resultCd={}, resultMsg={}",
                response.getResultCd(), response.getResultMsg());

        return ResponseEntity.ok(response);
    }

}
