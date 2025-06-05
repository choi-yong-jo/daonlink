package com.ssg.pjt.bo.sample.mapper;

import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    void insertSample(ReqSampleDTO sample);
    ResSampleDTO selectInsertedSample(@Param("title") String title);
}
