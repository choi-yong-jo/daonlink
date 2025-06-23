package com.ssg.pjt.api.controller;

import com.ssg.pjt.api.dto.ReqAmlSettlementHoldAccountDTO;
import com.ssg.pjt.api.dto.ReqPaymentOrderDTO;  //지불지시요청 DTO
import com.ssg.pjt.api.dto.ResPaymentOrderDTO;  //지불지시응답 DTO
import com.ssg.pjt.api.dto.ReqPaymentResultDTO; //지불지시결과요청 DTO
import com.ssg.pjt.api.dto.ResPaymentResultDTO; //지불지시결과응답 DTO
import com.ssg.pjt.api.service.PaymentService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Controller
@RequestMapping(value = "/api/if/pay") //지불
public class PaymentController {

    @Autowired
    private PaymentService paymentService;


    /**
     * 지불 지시
     * 여러건 한번에 요청
     * @return
     * @throws Exception
     */
    @PostMapping("/paymentOrder") //지불 지시
    @ResponseBody
    @Operation(summary = "[지불 지시]")
    public List<ResPaymentOrderDTO> paymentOrder(ReqPaymentOrderDTO param) throws Exception {
        Map<String, Object> pMap = new HashMap<>();
        List<ResPaymentOrderDTO> resultList = paymentService.getPaymentOrderList(pMap);

        return resultList;
    }


    /**
     * 지불 지시 결과
     * 여러건 한번에 요청
     * @return
     * @throws Exception
     */
    @PostMapping("/paymentResult")
    @ResponseBody
    @Operation(summary = "[지불 지시 결과]")
    public List<ResPaymentResultDTO> paymentResult(@RequestBody List<ReqPaymentResultDTO> param) throws Exception {

        List<ResPaymentResultDTO> resList = new ArrayList<ResPaymentResultDTO>();

        param.forEach(paramData -> {
            Map<String, Object> pMap = new HashMap<>();
            pMap.put("reqCode",paramData.getReqCode()); //파트너요청시스템소분류 3.지마켓지급
            pMap.put("reqSeq" ,paramData.getReqSeq());  //파트너요청시스템거래번호(송금거래번호)
            
            List<ResPaymentResultDTO> resultList = paymentService.getPaymentResultList(pMap);

            if(!resultList.isEmpty()){
                resList.add(paymentService.getPaymentResultList(pMap).get(0)); //처리여부 상태
            }
        });

        return resList;
    }



}