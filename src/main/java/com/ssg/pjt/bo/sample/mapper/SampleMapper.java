package com.ssg.pjt.bo.sample.mapper;

import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

/**
 * packageName    : com.ssg.pjt.bo.sample.mapper
 * fileName       : SampleMapper
 * author         : Daonlink
 * date           : 2025-06-04 오전 9:45
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
@Mapper
@Component
public interface SampleMapper {
    // 데이터 삽입 작업 수행 - 반환값은 삽입된 행 개수
    int insertSample(ReqSampleDTO dto);

    ResSampleDTO selectSample(ReqSampleDTO sample);

    List<ResSampleDTO> selectSampleList(ReqSampleDTO sample);

    int updateSample(ReqSampleDTO dto);

    int deleteSample(ReqSampleDTO dto);

}
