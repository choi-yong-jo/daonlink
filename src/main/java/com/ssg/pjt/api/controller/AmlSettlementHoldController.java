package com.ssg.pjt.api.controller;

import com.ssg.pjt.api.dto.ReqAmlSettlementHoldAccountDTO;
import com.ssg.pjt.api.dto.ReqAmlSettlementHoldDTO;
import com.ssg.pjt.api.service.AmlSettlementHoldService;
import com.ssg.pjt.biz.dto.AmlSettlementHoldDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping(value = "/api/if/aml")
public class AmlSettlementHoldController {

    @Autowired
    private AmlSettlementHoldService amlSettlementHoldService;

    /**
     *
     * @return
     * @throws Exception
     */
    @PostMapping("/settlementHold")
    @ResponseBody
    public List<AmlSettlementHoldDTO> settlementHold(ReqAmlSettlementHoldDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        pMap.put("fromDt",param.getFromDt());
        pMap.put("toDt",param.getToDt());
        List<AmlSettlementHoldDTO> resultList = amlSettlementHoldService.getAmlSettlementHoldList(pMap);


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