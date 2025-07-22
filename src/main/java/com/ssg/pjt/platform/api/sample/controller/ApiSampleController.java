package com.ssg.pjt.platform.api.sample.controller;

import com.ssg.pjt.platform.api.sample.dto.ResSampleDTO;
import com.ssg.pjt.platform.api.sample.dto.SrchSampleDTO;
import com.ssg.pjt.platform.api.sample.service.ApiSampleService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
/**
 * SampleController.java
 * Sample 용 RestController
 *
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping(value = "/api/v1.0/sample")
public class ApiSampleController {

	private final ApiSampleService cApiSampleService;

    /**
     * Sample Api
     * @param request
     * @param response
     * @param session
     * @param pSrchSampleDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "Sample용 단건 조회 API", description = "Sample용 단건 조회 API")
    @PostMapping("/sampleInfo")
    public ResSampleDTO sampleInfo(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody SrchSampleDTO pSrchSampleDTO) throws Exception{
        cApiSampleService.getSampleInfo();
        Map<String, Object> map = new HashMap<>();
        map.put("status","success");
        return cApiSampleService.getSampleInfo();
    }
	
}
