package com.ssg.pjt.bo.sample.service;

import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import org.springframework.http.ResponseEntity;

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

/*    ResponseEntity<ResSampleDTO> selectSample(ReqSampleDTO sample);
    ResponseEntity<List<ResSampleDTO>> selectAllSamples();
    ResponseEntity<String> updateSample(ReqSampleDTO sample);
    ResponseEntity<String> deleteSample(ReqSampleDTO sample);*/

}
