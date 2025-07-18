package com.ssg.pjt.platform.api.service;

import com.ssg.pjt.biz.dto.AmlSettlementHoldDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface AmlSettlementHoldService {

    /**
     * 정산중지/해제 대상 조회
     * @param pMap
     * @return
     */
    List<AmlSettlementHoldDTO> getAmlSettlementHoldList(Map<String, Object> pMap);

    /**
     * 건별 정산중지/해제 대상 조회
     * @param pMap
     * @return
     */
    List<AmlSettlementHoldDTO> getAmlSettlementHoldAccountList(Map<String, Object> pMap);

}
