package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.api.dto.ResPaymentOrderDTO;  //지불지시응답 dto
import com.ssg.pjt.api.dto.ResPaymentResultDTO; //지불지시결과응답 dto
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface PaymentMapper {

    /**
     * 지불 지시
     * @param param
     * @return
     */
    List<ResPaymentOrderDTO> selectPaymentOrderList(HashMap<String, Object> param);

    /**
     * 지불 지시 결과
     *
     * @param param
     * @return
     */
    List<ResPaymentResultDTO> selectPaymentResultList(Map<String, Object> param);

}
