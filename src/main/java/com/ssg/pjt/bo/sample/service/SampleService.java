package com.ssg.pjt.bo.sample.service;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

/**
 * packageName    : com.ssg.pjt.bo.sample.service
 * fileName       : SampleService
 * author         : Daonlink
 * date           : 2025-06-04 오전 9:46
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
public interface SampleService {
    ResponseEntity<ResponseDTO> insertSample(ReqSampleDTO sample);
    ResponseEntity<ResSampleDTO> selectSample(ReqSampleDTO sample);
    List<ResSampleDTO> selectSampleList(ReqSampleDTO sample);
    ResponseEntity<ResponseDTO> updateSample(ReqSampleDTO sample);
    ResponseEntity<ResponseDTO> deleteSample(ReqSampleDTO sample);
}
