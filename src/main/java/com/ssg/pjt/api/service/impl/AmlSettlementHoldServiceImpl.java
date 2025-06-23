package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.service.AmlSettlementHoldService;
import com.ssg.pjt.biz.dto.AmlSettlementHoldDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AmlSettlementHoldMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AmlSettlementHoldServiceImpl implements AmlSettlementHoldService {

    @Autowired
    AmlSettlementHoldMapper amlSettlementHoldMapper;

    /**
     * 정산중지/해제 대상 조회
     */
    @Override
    public List<AmlSettlementHoldDTO> getAmlSettlementHoldList(Map<String, Object> param) {
        return amlSettlementHoldMapper.selectAmlSettlementHoldList(param);
    }

    /**
     * 건별 정산중지/해제 대상 조회
     */
    @Override
    public List<AmlSettlementHoldDTO> getAmlSettlementHoldAccountList(Map<String, Object> param) {
        return amlSettlementHoldMapper.selectAmlSettlementHoldAccountList(param);
    }
}
