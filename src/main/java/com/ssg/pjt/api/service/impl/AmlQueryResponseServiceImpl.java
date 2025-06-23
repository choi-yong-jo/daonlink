package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.service.AmlQueryResponseService;
import com.ssg.pjt.biz.dto.AmlQueryResponseDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.AmlQueryResponseMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AmlQueryResponseServiceImpl implements AmlQueryResponseService {

    @Autowired
    AmlQueryResponseMapper amlQueryResponseMapper;

    /**
     * WLF(WatchList Filtering) 조회
     */
    @Override
    public List<AmlQueryResponseDTO> getWatchListFilteringList(Map<String, Object> param) {
        return amlQueryResponseMapper.selectWatchListFilteringList(param);
    }

    /**
     * RA(Risk Assessment) 조회
     */
    @Override
    public List<AmlQueryResponseDTO> getRiskAssessmentList(Map<String, Object> param) {
//        return amlQueryResponseMapper.selectRiskAssessmentList(param);
        return amlQueryResponseMapper.selectWatchListFilteringList(param);
    }

    /**
     * AML 인증 결과 조회
     */
    @Override
    public List<AmlQueryResponseDTO> getAmlAuthResultList(Map<String, Object> param) {
//        return amlQueryResponseMapper.selectAmlAuthResultList(param);
        return amlQueryResponseMapper.selectWatchListFilteringList(param);
    }
}
