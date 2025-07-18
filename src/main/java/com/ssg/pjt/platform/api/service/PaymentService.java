package com.ssg.pjt.platform.api.service;

import com.ssg.pjt.platform.api.dto.ResPaymentOrderDTO;
import com.ssg.pjt.platform.api.dto.ResPaymentResultDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface PaymentService {

    /**
     * 지급  지시
     * @param pMap
     * @return
     */
    List<ResPaymentOrderDTO> getPaymentOrderList(Map<String, Object> pMap);

    /**
     * 지급 지시 결과
     * @param pMap
     * @return
     */
    List<ResPaymentResultDTO> getPaymentResultList(Map<String, Object> pMap);


}
