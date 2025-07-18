package com.ssg.pjt.platform.api.service;

import com.ssg.pjt.platform.api.dto.ResAmlQueryResponseDTO;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Service
public interface AmlQueryResponseService {

    /**
     * WLF(WatchList Filtering) 조회
     * @param pMap
     * @return
     */
    List<ResAmlQueryResponseDTO> getWatchListFilteringList(Map<String, Object> pMap);

    /**
     * RA(Risk Assessment) 조회
     * @param pMap
     * @return
     */
    List<ResAmlQueryResponseDTO> getRiskAssessmentList(Map<String, Object> pMap);

    /**
     * AML 인증 결과 조회
     * @param pMap
     * @return
     */
    List<ResAmlQueryResponseDTO> getAmlAuthResultList(Map<String, Object> pMap);

    /**
     * AML KYC 인증 등록요청 ( INC -> AML )
     * @param pMap
     * @return
     */
    List<ResAmlQueryResponseDTO> getAmlKycAuthRegister(Map<String, Object> pMap) throws IOException;

}
