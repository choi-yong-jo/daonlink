package com.ssg.pjt.api.controller;

import com.ssg.pjt.api.dto.ReqAmlQueryResponseDTO;
import com.ssg.pjt.biz.dto.AmlQueryResponseDTO;
import com.ssg.pjt.api.service.AmlQueryResponseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tags;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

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
     * @throws Exception
     */
    @PostMapping("/watchListFiltering")
    @ResponseBody
    @Operation(summary = "[WLF(WatchList Filtering) 조회]")
    public List<AmlQueryResponseDTO> watchListFiltering(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        log.info("param :: " + param.toString());

        List<AmlQueryResponseDTO> resultList = amlQueryResponseService.getWatchListFilteringList(pMap);

        return resultList;
    }

    /**
     * RA(Risk Assessment) 조회
     * @return resultList
     * @throws Exception
     */
    @PostMapping("/riskAssessment")
    @ResponseBody
    @Operation(summary = "[RA(Risk Assessment) 조회]")
    public List<AmlQueryResponseDTO> riskAssessment(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        List<AmlQueryResponseDTO> resultList = amlQueryResponseService.getRiskAssessmentList(pMap);

        return resultList;
    }

    /**
     * AML 인증 결과 조회
     * @return resultList
     * @throws Exception
     */
    @PostMapping("/amlAuthResult")
    @ResponseBody
    @Operation(summary = "[AML 인증 결과 조회]")
    public List<AmlQueryResponseDTO> amlAuthResult(ReqAmlQueryResponseDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());

        pMap.put("bnkCd", param.getBnkCd());
        pMap.put("accNo", param.getAccNo());
        pMap.put("bizNo", param.getBizNo());

        List<AmlQueryResponseDTO> resultList = amlQueryResponseService.getAmlAuthResultList(pMap);

        return resultList;
    }
}