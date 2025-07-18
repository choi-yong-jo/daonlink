package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.platform.api.dto.ResAmlQueryResponseDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;

@Mapper
@Component
public interface AmlQueryResponseMapper {

    /**
     * WLF(WatchList Filtering) 조회
     * @param param
     * @return
     */
    List<ResAmlQueryResponseDTO> selectWatchListFilteringList(Map<String, Object> param);

    /**
     * RA(Risk Assessment) 조회
     * @param param
     * @return
     */
    List<ResAmlQueryResponseDTO> selectRiskAssessmentList(Map<String, Object> param);

    /**
     * AML 인증 결과 조회
     * @param param
     * @return
     */
    List<ResAmlQueryResponseDTO> selectAmlAuthResultList(Map<String, Object> param);


    /**
     * AML KYC 인증 등록요청 ( INC -> AML )
     * @param param
     * @return
     */
    List<ResAmlQueryResponseDTO> selectAmlKycAuthRegister(Map<String, Object> param);


}
