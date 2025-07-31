package com.ssg.pjt.platform.backoffice.api.system.commonCode.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.RequestUtils;
import com.ssg.pjt.platform.backoffice.api.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ResLoginDTO;
import com.ssg.pjt.platform.backoffice.api.login.service.LoginService;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.ResCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiCommonCodeController")
@RequestMapping(value = "/api/CommonCode")
public class CommonCodeController {

    private final CommonCodeService commonCodeService;

    /**
     * 공통 코드 조회
     * 제공된 파라미터를 기반으로 공통 코드 목록을 가져옵니다.
     * 이 메서드는 CommonService와 상호작용하여 필요한 데이터를 가져오며,
     * 해당 공통 코드 목록을 포함하는 DTO 형태로 반환합니다.
     *
     * @param  cSrchCommonCodeDTO : 공통 코드 목록을 조회하는 데 필요한 파라미터를 포함하는 DTO
     * @return 공통 코드 목록이 "rows"라는 키로 포함된 맵
     * @throws Exception 공통 코드 조회 과정에서 오류가 발생한 경우
     */
    @PostMapping(value = "/getCommonCodeList")
    @Operation(summary = "공통코드", description = "공통코드")
    public ResCommonCodeDTO getCommonCodeList(HttpServletRequest request, HttpServletResponse response, HttpSession session
                                                    ,@Valid @RequestBody SrchCommonCodeDTO cSrchCommonCodeDTO ) throws Exception {


        return commonCodeService.getCommonCodeList(cSrchCommonCodeDTO);
    }
}