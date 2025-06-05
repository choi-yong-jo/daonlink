package com.ssg.pjt.bo.sample.service.impl;

import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.mapper.SampleMapper;
import com.ssg.pjt.bo.sample.service.SampleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 * packageName    : com.ssg.pjt.bo.sample.service.impl
 * fileName       : SampleServiceImpl
 * author         : Daonlink
 * date           : 2025-06-04 오전 10:37
 * description    :
 * ===========================================================
 * DATE              AUTHOR             NOTE
 * -----------------------------------------------------------
 * 2025-06-04        Daonlink       최초 생성
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SampleServiceImpl implements SampleService {

    private final SampleMapper sampleMapper;

    @Override
    public ResponseEntity<ResponseDTO> insertSample(ReqSampleDTO dto) {
        ResponseDTO response = new ResponseDTO();
        try {
            log.info("Insert Sample: {}", dto);

            // 데이터 삽입 수행
            sampleMapper.insertSample(dto);

            // 성공 응답 데이터 설정
            response.setHttpStatus(HttpStatus.OK.value());
            response.setCode("SUCCESS");
            response.setMessage("Sample inserted successfully.");
            response.setData(null); // 필요 시 삽입된 데이터 반환 설정 가능
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Exception occurred while inserting sample: {}", e.getMessage());

            // 실패 응답 데이터 설정
            response.setHttpStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.setCode("ERROR");
            response.setMessage("Error occurred while inserting sample.");
            response.setData(null);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }





/*    @Override
    public ResponseEntity<ResSampleDTO> selectSample(ReqSampleDTO sample) {
        ResSampleDTO result = sampleMapper.selectSample(sample);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @Override
    public ResponseEntity<List<ResSampleDTO>> selectAllSamples() {
        List<ResSampleDTO> result = sampleMapper.selectAllSamples();
        return ResponseEntity.ok(result);
    }

    @Override
    public ResponseEntity<String> updateSample(ReqSampleDTO sample) {
        sampleMapper.updateSample(sample);
        return ResponseEntity.ok("Sample updated successfully.");
    }

    @Override
    public ResponseEntity<String> deleteSample(ReqSampleDTO sample) {
        sampleMapper.deleteSample(sample);
        return ResponseEntity.ok("Sample deleted successfully.");
    }*/
}
