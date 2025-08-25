package com.ssg.pjt.platform.backoffice.api.common.commonCode.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.platform.backoffice.api.common.commonCode.dto.req.ReqCommonCodeListDTO;
import com.ssg.pjt.platform.backoffice.api.common.commonCode.dto.res.ResCommonCodeListDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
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

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeCommonCommonCodeController")
@RequestMapping(value = "/api/common/commonCode")
public class CommonCodeController {

    private final CommonCodeService commonCodeService;

    /**
     * 공통 코드 조회
     * 제공된 파라미터를 기반으로 공통 코드 목록을 가져옵니다.
     * 이 메서드는 CommonService와 상호작용하여 필요한 데이터를 가져오며,
     * 해당 공통 코드 목록을 포함하는 DTO 형태로 반환합니다.
     *
     * @param  cReqCommonCodeListDTO : 공통 코드 목록을 조회하는 데 필요한 파라미터를 포함하는 DTO
     * @return 공통 코드 목록이 "rows"라는 키로 포함된 맵
     * @throws Exception 공통 코드 조회 과정에서 오류가 발생한 경우
     */
    @PostMapping(value = "/getCommonCodeList")
    @Operation(summary = "공통코드목록 조회", description = "공통코드목록 조회")
    public ResCommonCodeListDTO getCommonCodeList(HttpServletRequest request, HttpServletResponse response, HttpSession session
                                                    , @Valid @RequestBody ReqCommonCodeListDTO cReqCommonCodeListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return commonCodeService.getCommonCodeList(cReqCommonCodeListDTO);
    }


}