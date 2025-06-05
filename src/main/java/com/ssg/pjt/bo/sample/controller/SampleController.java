package com.ssg.pjt.bo.sample.controller;

import com.ssg.pjt.biz.dto.MenuMasterDTO;
import com.ssg.pjt.biz.dto.ResponseDTO;
import com.ssg.pjt.bo.sample.dto.ReqSampleDTO;
import com.ssg.pjt.bo.sample.dto.ResSampleDTO;
import com.ssg.pjt.bo.sample.service.SampleService;
import com.ssg.pjt.core.utils.response.CommonResponse;
import com.ssg.pjt.core.utils.response.ResponseUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<CommonResponse<ResponseEntity<ResponseDTO>>> insertSample(@RequestBody ReqSampleDTO sampleDto) {
        log.info("### Sample insert 요청: {}", sampleDto);
        // 결과 처리
        ResponseEntity<ResponseDTO> result = sampleService.insertSample(sampleDto);
        log.info("### Sample insert 응답: {}", result.getBody());
        return ResponseUtil.ok(result);
    }

    @Operation(summary = "샘플 조회", description = "샘플 1개 조회")
    @PostMapping("/select")
    public ResponseEntity<CommonResponse<ResponseEntity<ResSampleDTO>>> selectSample(@RequestBody ReqSampleDTO sampleDto) {
        log.info("### Sample select 요청: {}", sampleDto);
        // 결과 처리
        ResponseEntity<ResSampleDTO> result = sampleService.selectSample(sampleDto);
        log.info("### Sample select 응답: {}", result.getBody());
        return ResponseUtil.ok(result);
    }
    @Operation(summary = "샘플 리스트 조회", description = "샘플 리스트 조회")
    @PostMapping("/list")
    public ResponseEntity<CommonResponse<List<ResSampleDTO>>> selectAllSamples(@RequestBody ReqSampleDTO sampleDto) {

        List<ResSampleDTO> result = sampleService.selectSampleList(sampleDto);
        return ResponseUtil.ok(result);
    }

    @Operation(summary = "샘플 수정", description = "샘플 수정")
    @PutMapping("/update")
    public ResponseEntity<CommonResponse<ResponseEntity<ResponseDTO>>> updateSample(@RequestBody ReqSampleDTO sampleDto) {
        log.info("### Sample update 요청: {}", sampleDto);
        // 결과 처리
        ResponseEntity<ResponseDTO> result = sampleService.updateSample(sampleDto);
        log.info("### Sample update 응답: {}", result.getBody());
        return ResponseUtil.ok(result);
    }

    @Operation(summary = "샘플 삭제", description = "샘플 삭제")
    @DeleteMapping("/delete")
    public ResponseEntity<CommonResponse<ResponseEntity<ResponseDTO>>> deleteSample(@RequestBody ReqSampleDTO sampleDto) {
        log.info("### Sample delete 요청: {}", sampleDto);
        // 결과 처리
        ResponseEntity<ResponseDTO> result = sampleService.deleteSample(sampleDto);
        log.info("### Sample delete 응답: {}", result.getBody());
        return ResponseUtil.ok(result);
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
