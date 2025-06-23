package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.service.PaymentService;
import com.ssg.pjt.api.dto.ResPaymentOrderDTO;
import com.ssg.pjt.api.dto.ResPaymentResultDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.PaymentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PaymentServiceImpl implements PaymentService {

    @Autowired
    PaymentMapper paymentMapper;

    /**
     * 지불 지시
     */
    @Override
    public List<ResPaymentOrderDTO> getPaymentOrderList(Map<String, Object> pMap) {
        HashMap<String, Object> param = new HashMap<>();
        return paymentMapper.selectPaymentOrderList(param);
    }

    /**
     * 지불 지시 결과
     */
    @Override
    public List<ResPaymentResultDTO> getPaymentResultList(Map<String, Object> param) {
//        HashMap<String, Object> param = new HashMap<>();
        return paymentMapper.selectPaymentResultList(param);
    }
    
}
