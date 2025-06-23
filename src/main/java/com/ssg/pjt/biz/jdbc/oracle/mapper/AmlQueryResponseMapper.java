package com.ssg.pjt.biz.jdbc.oracle.mapper;

import com.ssg.pjt.biz.dto.AmlQueryResponseDTO;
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
    List<AmlQueryResponseDTO> selectWatchListFilteringList(Map<String, Object> param);

    /**
     * RA(Risk Assessment) 조회
     * @param param
     * @return
     */
    List<AmlQueryResponseDTO> selectRiskAssessmentList(Map<String, Object> param);

    /**
     * AML 인증 결과 조회
     * @param param
     * @return
     */
    List<AmlQueryResponseDTO> selectAmlAuthResultList(Map<String, Object> param);

}
