package com.ssg.pjt.api.service;

import com.ssg.pjt.biz.dto.AmlQueryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface AmlQueryResponseService {

    /**
     * WLF(WatchList Filtering) 조회
     * @param pMap
     * @return
     */
    List<AmlQueryResponseDTO> getWatchListFilteringList(Map<String, Object> pMap);

    /**
     * RA(Risk Assessment) 조회
     * @param pMap
     * @return
     */
    List<AmlQueryResponseDTO> getRiskAssessmentList(Map<String, Object> pMap);

    /**
     * AML 인증 결과 조회
     * @param pMap
     * @return
     */
    List<AmlQueryResponseDTO> getAmlAuthResultList(Map<String, Object> pMap);
}
