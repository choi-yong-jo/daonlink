package com.ssg.pjt.bo.sample.controller;

import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import com.ssg.pjt.bo.sample.service.SampleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController
@Tag(name = "Sample API", description = "CRUD API Sample")
@RequestMapping("/api/sample")
public class SampleController {

    @Autowired
    private final SampleService sampleService;

    @Operation(summary = "샘플 등록", description = "샘플을 등록합니다.")
    @PostMapping("/insert")
    public ResponseEntity<ResponseDTO> insertSample(@RequestBody ReqSampleDTO sampleDto) {
        log.info("### Sample insert 요청: {}", sampleDto);

        // 결과 처리
        ResponseEntity<ResponseDTO> response = sampleService.insertSample(sampleDto);
        log.info("### Sample insert 응답: {}", response.getBody());
        return response;
    }



/**
    @GetMapping("/select")
    public ResponseEntity<ResSampleDTO> selectSample(@RequestBody ReqSampleDTO sample) {
        return sampleService.selectSample(sample);
    }

    @GetMapping("/selectlist")
    public ResponseEntity<List<ResSampleDTO>> selectAllSamples() {
        return sampleService.selectAllSamples();
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateSample(@RequestBody ReqSampleDTO sample) {
        return sampleService.updateSample(sample);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteSample(@PathVariable ReqSampleDTO sample) {
        return sampleService.deleteSample(sample);
    }*/
}
