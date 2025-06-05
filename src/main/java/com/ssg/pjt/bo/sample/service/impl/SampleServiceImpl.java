package com.ssg.pjt.bo.sample.service.impl;

import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import com.ssg.pjt.bo.sample.mapper.SampleMapper;
import com.ssg.pjt.bo.sample.service.SampleService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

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
// 삽입 작업 수행
        int result = sampleMapper.insertSample(dto);

        // 성공 여부 확인 후 ResponseEntity 생성
        if (result > 0) {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Insert successful.");
            response.setCode("SUCCESS");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Insert failed.");
            response.setCode("FAILURE");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Override
    public ResponseEntity<ResSampleDTO> selectSample(ReqSampleDTO dto) {
        // Mapper에서 데이터 가져오기
        ResSampleDTO result = sampleMapper.selectSample(dto);

        // 결과가 null인지 확인하여 적절한 ResponseEntity로 반환
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @Override
    public List<ResSampleDTO> selectSampleList(ReqSampleDTO dto) {
        return sampleMapper.selectSampleList(dto);
    }

    @Override
    public ResponseEntity<ResponseDTO> updateSample(ReqSampleDTO dto) {
        // 갱신 작업 수행
        int result = sampleMapper.updateSample(dto);

        // 성공 여부 확인 후 ResponseEntity 생성
        if (result > 0) {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Update successful.");
            response.setCode("SUCCESS");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Update failed.");
            response.setCode("FAILURE");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @Override
    public ResponseEntity<ResponseDTO> deleteSample(ReqSampleDTO dto) {
        // 갱신 작업 수행
        int result = sampleMapper.deleteSample(dto);

        // 성공 여부 확인 후 ResponseEntity 생성
        if (result > 0) {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Delete successful.");
            response.setCode("SUCCESS");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } else {
            ResponseDTO response = new ResponseDTO();
            response.setMessage("Delete failed.");
            response.setCode("FAILURE");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

}
