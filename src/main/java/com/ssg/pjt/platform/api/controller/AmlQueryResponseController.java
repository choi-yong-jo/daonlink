package com.ssg.pjt.platform.api.controller;

import com.ssg.pjt.platform.api.dto.ReqAmlQueryResponseDTO;
import com.ssg.pjt.platform.api.dto.ResAmlQueryResponseDTO;
import com.ssg.pjt.platform.api.service.AmlQueryResponseService;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping(value = "/api/if/aml")
public class AmlQueryResponseController {

    @Autowired
    private AmlQueryResponseService amlQueryResponseService;

    /**
     * WLF(WatchList Filtering) 조회
     * @return resultList
     */
    @PostMapping("/watchListFiltering")
    @ResponseBody
    @Operation(summary = "[WLF(WatchList Filtering) 조회]")
    public List<ResAmlQueryResponseDTO> watchListFiltering(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        log.info("param :: " + param.toString());

        List<ResAmlQueryResponseDTO> resultList = new ArrayList<>();

        try {
             resultList = amlQueryResponseService.getWatchListFilteringList(pMap);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return resultList;
    }

    /**
     * RA(Risk Assessment) 조회
     * @return resultList
     */
    @PostMapping("/riskAssessment")
    @ResponseBody
    @Operation(summary = "[RA(Risk Assessment) 조회]")
    public List<ResAmlQueryResponseDTO> riskAssessment(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        List<ResAmlQueryResponseDTO> resultList = new ArrayList<>();

        try {
            resultList = amlQueryResponseService.getRiskAssessmentList(pMap);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return resultList;
    }

    /**
     * AML 인증 결과 조회
     * @return resultList
     */
    @PostMapping("/amlAuthResult")
    @ResponseBody
    @Operation(summary = "[AML 인증 결과 조회]")
    public List<ResAmlQueryResponseDTO> amlAuthResult(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        List<ResAmlQueryResponseDTO> resultList = new ArrayList<>();

        try {
            resultList = amlQueryResponseService.getAmlAuthResultList(pMap);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return resultList;
    }

    /**
     * AML KYC 인증 등록요청 ( INC -> AML )
     * @return resultList
     */
    @PostMapping("/amlKycAuthRegister")
    @ResponseBody
    @Operation(summary = "[AML KYC 인증 등록요청]")
    public List<ResAmlQueryResponseDTO> amlKycAuthRegister(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        Map<String, Object> resMap = new HashMap<>();
        Map<String, Object> resKycMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        List<ResAmlQueryResponseDTO> resultList = new ArrayList<>();

        try {
            resultList = amlQueryResponseService.getAmlKycAuthRegister(pMap);

            log.info("resKycMap :: " + resKycMap);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        resMap.put("resCode", ResultCode.OK);
        resMap.put("resMessage", "AML 정상 등록요청 되었습니다.");

        return resultList;
    }


}