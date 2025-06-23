package com.ssg.pjt.api.controller;

import com.ssg.pjt.api.dto.ReqAmlCheckerDTO;
import com.ssg.pjt.biz.dto.ResAmlCheckerDTO;
import com.ssg.pjt.api.service.AmlCheckerService;
import com.ssg.pjt.biz.dto.ResAmlCheckerListDTO;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Slf4j
@RestController
@RequestMapping(value = "/api/if/aml")
public class AmlCheckerController {

    @Autowired
    AmlCheckerService amlCheckerService;

    /**
     * AML Checker API (KYC 대상 조회) - 단건 조회
     */
    @Operation(summary = "[AML Checker API (KYC 대상 조회) - 단건 조회]")
    @PostMapping("/amlChecker")
    public List<ResAmlCheckerDTO> amlChecker(ReqAmlCheckerDTO parm) throws Exception{

        List<ResAmlCheckerDTO> amlChecker = amlCheckerService.getAmlChecker(parm);

        return amlChecker;
    }

    /**
     * AML Checker API (KYC 대상 조회) - 리스트 조회
     */
    @Operation(summary = "[AML Checker API (KYC 대상 조회) - 리스트 조회]")
    @PostMapping("/amlCheckerList")
    public ResponseEntity<ResAmlCheckerListDTO> amlCheckerList(@RequestBody List<ReqAmlCheckerDTO> parmList) throws Exception{

        log.info("AML Checker 요청 건수: {}", parmList.size());

        // 전체 결과 리스트
//        List<ResAmlCheckerListDTO> amlChekerList = amlCheckerService.getAmlCheckerList(parmList);
        ResAmlCheckerListDTO response = amlCheckerService.getAmlCheckerList(parmList);

        log.info("AML Checker 응답 결과: resultCd={}, resultMsg={}, data size={}",
                response.getResultCd(), response.getResultMsg(),
                response.getData() != null ? response.getData().size() : 0);

        return ResponseEntity.ok(response);
    }


}
