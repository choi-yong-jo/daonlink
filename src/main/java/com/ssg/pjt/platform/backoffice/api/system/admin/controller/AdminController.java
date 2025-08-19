package com.ssg.pjt.platform.backoffice.api.system.admin.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.admin.service.AdminService;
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
@RestController(value = "BackOfficeApiAdminController")
@RequestMapping(value = "/api/adminMng")
public class AdminController {

    private final AdminService cAdminService;

    /**
     * 시스템 관리 > 관리자 관리 > 조회
     * 관리자 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cSrchAdminListDTO
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getMngrManageList")
    @Operation(summary = "관리자 목록 조회", description = "관리자 목록 조회")
    public ResAdminListDTO getMngrManageList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody SrchAdminListDTO cSrchAdminListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminList(cSrchAdminListDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 수정
     * 관리자 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cSrchAdminDetailDTO
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getAdminDetail")
    @Operation(summary = "관리자 상세 조회", description = "관리자 상세 조회")
    public ResAdminDetailDTO getAdminDetail(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody SrchAdminDetailDTO cSrchAdminDetailDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminDetail(cSrchAdminDetailDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 조회조건
     * 시스템 관리 > 관리자 관리 > 등록/수정 팝업
     * 관리자 권한 그룹 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 목록 조회", description = "관리자 권한 그룹 목록 조회")
    @PostMapping(value = "/getAdminAuthGrpList")
    public ResAdminAuthGrpListDTO getAdminAuthGrpList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminAuthGrpList();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 조회조건
     * 시스템 관리 > 관리자 관리 > 등록/수정 팝업
     * 관리자 권한 그룹 상세 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/getAdminAuthGrpDtlList")
    public ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            ,@Valid @RequestBody SrchAdminAuthGrpDtlDTO pSrchAdminAuthGrpDtlDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminAuthGrpDtlList(pSrchAdminAuthGrpDtlDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정
     * 관리자 등록/수정 처리
     * @param request
     * @param response
     * @param session
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/saveAdminMng")
    public ResAdminSaveDTO saveAdminMng(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody AdminDTO cAdminDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.saveAdmin( cApiHeaderDTO.getHdrAdminUuid(), cAdminDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * 관리자 삭제 처리
     * @param request
     * @param response
     * @param session
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/removeAdmin")
    public ResAdminRemoveDTO removeAdmin(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody AdminRemoveDTO cAdminRemoveDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.removeAdmin( cApiHeaderDTO.getHdrAdminUuid(), cAdminRemoveDTO);
    }



    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 로그인ID 중복 검사
     * 로그인ID 중복 검사
     * @param request
     * @param response
     * @param session
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/loginIdCheck")
    public ResAdminCheckDTO loginIdCheck(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody AdminCheckDTO cAdminCheckDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminLoginIdCheck(cAdminCheckDTO);
    }



}
