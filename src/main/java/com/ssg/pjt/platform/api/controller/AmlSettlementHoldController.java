package com.ssg.pjt.platform.api.controller;

import com.ssg.pjt.platform.api.dto.ReqAmlSettlementHoldAccountDTO;
import com.ssg.pjt.platform.api.dto.ReqAmlSettlementHoldDTO;
import com.ssg.pjt.platform.api.service.AmlSettlementHoldService;
import com.ssg.pjt.platform.api.service.InterfaceLogService;
import com.ssg.pjt.biz.dto.AmlSettlementHoldDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Slf4j
@Controller
@RequestMapping(value = "/api/if/aml")
public class AmlSettlementHoldController {

    @Autowired
    private AmlSettlementHoldService amlSettlementHoldService;

    @Autowired
    private InterfaceLogService interfaceLogService;
    /**
     *
     * @return
     * @throws Exception
     */
    @PostMapping("/settlementHold")
    @ResponseBody
    public List<AmlSettlementHoldDTO> settlementHold(HttpServletRequest request, HttpServletResponse response, ReqAmlSettlementHoldDTO param) throws Exception {
        Date startDt = new Date();
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());
        List<AmlSettlementHoldDTO> resultList = amlSettlementHoldService.getAmlSettlementHoldList(pMap);

        interfaceLogService.saveLog(request,response,param.getTransactionId(),startDt,"IN","00","성공","user");

//
//        for(Map.Entry<String,String> entry : headers.entrySet()){
//            System.out.println("key: " + entry.getKey() + " value: " + entry.getValue());
//        }

        return resultList;
    }
    /**
     *
     * @return
     * @throws Exception
     */
    @PostMapping("/settlementHoldAccount")
    @ResponseBody
    public List<AmlSettlementHoldDTO> settlementHoldAccount(@RequestBody List<ReqAmlSettlementHoldAccountDTO> param) throws Exception {

        List<AmlSettlementHoldDTO> resList = new ArrayList<AmlSettlementHoldDTO>();

        param.forEach(paramData -> {
            Map<String, Object> pMap = new HashMap<>();
            pMap.put("bnkCd",paramData.getBnkCd());
            pMap.put("accNo",paramData.getAccNo());
            pMap.put("bizNo",paramData.getBizNo());
            List<AmlSettlementHoldDTO> resultList = amlSettlementHoldService.getAmlSettlementHoldAccountList(pMap);
            if(!resultList.isEmpty()){
                resList.add(amlSettlementHoldService.getAmlSettlementHoldAccountList(pMap).get(0));
            }
        });

        return resList;
    }
}