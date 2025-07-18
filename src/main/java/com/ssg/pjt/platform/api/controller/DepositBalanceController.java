package com.ssg.pjt.platform.api.controller;

import com.ssg.pjt.platform.api.dto.ReqDepositBalanceInquiryDTO;
import com.ssg.pjt.platform.api.service.DepositBalanceService;
import com.ssg.pjt.biz.dto.ResDepositBalanceInquiryDTO;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/**
 *  통장 잔액 내역
 */
@Slf4j
@RestController
@RequestMapping(value = "/api/if/aml")
public class DepositBalanceController {

    @Autowired
    DepositBalanceService depositBalanceService;

    @Operation(summary = "[통장 잔액 내역]")
    @PostMapping("/depositBalance")
    public ResponseEntity<ResDepositBalanceInquiryDTO> depositBalance(@RequestBody ReqDepositBalanceInquiryDTO parm) throws Exception{

        log.info("통장 잔액 내역 조회 요청: {}", parm);

        ResDepositBalanceInquiryDTO response = depositBalanceService.getDepositBalanceList(parm);

        log.info("통장 잔액 내역 결과: resultCd={}, resultMsg={}",
                response.getResultCd(), response.getResultMsg());

        return ResponseEntity.ok(response);
    }

}
