package com.ssg.pjt.platform.api.service.impl;

import com.ssg.pjt.platform.api.service.PaymentService;
import com.ssg.pjt.platform.api.dto.ResPaymentOrderDTO;
import com.ssg.pjt.platform.api.dto.ResPaymentResultDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.PaymentMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    public List<ResPaymentOrderDTO> getPaymentOrderList(Map<String, Object> param) {
        return paymentMapper.selectPaymentOrderList(param);
    }

    /**
     * 지불 지시 결과
     */
    @Override
    public List<ResPaymentResultDTO> getPaymentResultList(Map<String, Object> param) {
        return paymentMapper.selectPaymentResultList(param);
    }
    
}
