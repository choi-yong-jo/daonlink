package com.ssg.pjt.platform.backoffice.api.system.admin.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.res.*;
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
     * @param cReqAdminListDTO
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getMngrManageList")
    @Operation(summary = "관리자 목록 조회", description = "관리자 목록 조회")
    public ResAdminListDTO getMngrManageList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminListDTO cReqAdminListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminList(cReqAdminListDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 수정
     * 관리자 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cReqAdminDetailDTO
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getAdminDetail")
    @Operation(summary = "관리자 상세 조회", description = "관리자 상세 조회")
    public ResAdminDetailDTO getAdminDetail(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminDetailDTO cReqAdminDetailDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminDetail(cReqAdminDetailDTO);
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
            , @Valid @RequestBody ReqSaveAdminDTO cReqSaveAdminDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.saveAdmin( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveAdminDTO);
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
            , @Valid @RequestBody ReqRemoveAdminDTO cReqRemoveAdminDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.removeAdmin( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveAdminDTO);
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
            , @Valid @RequestBody ReqAdminCheckDTO cReqAdminCheckDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminLoginIdCheck(cReqAdminCheckDTO);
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
    public ResAdminAdminAuthGrpListDTO getAdminAuthGrpList(HttpServletRequest request, HttpServletResponse response, HttpSession session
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
    public ResAdminAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            ,@Valid @RequestBody ReqAdminAdminAuthGrpDtlListDTO cReqAdminAdminAuthGrpDtlListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminService.getAdminAuthGrpDtlList(cReqAdminAdminAuthGrpDtlListDTO);
    }



}
