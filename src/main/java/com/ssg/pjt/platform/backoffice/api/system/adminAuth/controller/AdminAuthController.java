package com.ssg.pjt.platform.backoffice.api.system.adminAuth.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthAdminListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.ReqAdminAuthGrpDtlListDTO;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.req.ReqAdminAuthMenuMappingListDTO;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.req.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.dto.res.*;
import com.ssg.pjt.platform.backoffice.api.system.adminAuth.service.AdminAuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Parameters;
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
@RestController(value = "BackOfficeApiAdminAuthController")
@RequestMapping(value = "/api/adminAuth")
public class AdminAuthController {

    private final AdminAuthService cAdminAuthService;

    /**
     * 시스템 관리 > 관리자 권한 관리 > 검색
     * 관리자 권한 그룹 목록 검색
     * @date 2025-08-19
     * @param request
     * @param response
     * @param session
     * @param cReqAdminAuthGrpListDTO
     * @param cApiHeaderDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 목록 조회", description = "관리자 목록 조회")
    @Parameters({
            @Parameter(name = "srchAdminAuthGrpNm", description = "관리자권한그룹명", example = "테스트")
    })
    @PostMapping(value = "/getAdminAuthGrpList")
    public ResAdminAuthGrpListDTO getAdminAuthGrpList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminAuthGrpListDTO cReqAdminAuthGrpListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.getAdminAuthGrpList(cReqAdminAuthGrpListDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 상세 목록 조회
     * @date 2025-08-19
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/getAdminAuthGrpDtlList")
    public ResAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminAuthGrpDtlListDTO pReqAdminAuthGrpDtlListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.getAdminAuthGrpDtlList(pReqAdminAuthGrpDtlListDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 상세 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/getAuthMenuMappingList")
    public ResAdminAuthMenuMappingListDTO getAuthMenuMappingList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminAuthMenuMappingListDTO pReqAdminAuthMenuMappingListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.getAuthMenuMappingList(pReqAdminAuthMenuMappingListDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 상세 목록 조회
     * @date 2025-08-20
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/getAdminAuthAdminList")
    public ResAdminAuthAdminListDTO getAdminAuthAdminList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminAuthAdminListDTO cReqAdminAuthAdminListDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.getAdminAuthAdminList(cReqAdminAuthAdminListDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @date 2025-08-22
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 저장 처리", description = "관리자 권한 그룹 저장 처리")
    @PostMapping(value = "/saveAdminAuthGrpMst")
    public ResSaveAdminAuthGrpDTO saveAdminAuthGrpMst(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqSaveAdminAuthGrpDTO cReqSaveAdminAuthGrpDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.saveAdminAuthGrp( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveAdminAuthGrpDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @date 2025-08-22
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 저장 처리", description = "관리자 권한 그룹 저장 처리")
    @PostMapping(value = "/saveAdminAuthGrpDtl")
    public ResSaveAdminAuthGrpDtlDTO saveAdminAuthGrpDtl(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqSaveAdminAuthGrpDtlDTO cReqSaveAdminAuthGrpDtlDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.saveAdminAuthGrpDtl( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveAdminAuthGrpDtlDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 저장 처리
     * @date 2025-08-22
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 메뉴 매핑 저장 처리", description = "관리자 권한 그룹 메뉴 매핑 저장 처리")
    @PostMapping(value = "/saveAuthMenuMapping")
    public ResAdminAuthMenuMappingSaveDTO saveAuthMenuMapping(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqSaveAuthMenuMappingDTO cReqSaveAuthMenuMappingDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.saveAdminAuthMenuMapping( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveAuthMenuMappingDTO);
    }

    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 삭제 처리
     * @date 2025-08-22
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 메뉴 매핑 저장 처리", description = "관리자 권한 그룹 메뉴 매핑 저장 처리")
    @PostMapping(value = "/removeAdminAuthGrpMst")
    public ResRemoveAdminAuthGrpDTO removeAdminAuthGrpMst(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqRemoveAdminAuthGrpDTO cReqRemoveAdminAuthGrpDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.removeAdminAuthGrpMst( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveAdminAuthGrpDTO);
    }


    /**
     * 시스템 관리 > 관리자 권한 관리
     * 관리자 권한 그룹 삭제 처리
     * @date 2025-08-22
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 메뉴 매핑 저장 처리", description = "관리자 권한 그룹 메뉴 매핑 저장 처리")
    @PostMapping(value = "/removeAdminAuthGrpDtl")
    public ResRemoveAdminAuthGrpDtlDTO removeAdminAuthGrpDtl(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqRemoveAdminAuthGrpDtlDTO cReqRemoveAdminAuthGrpDtlDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return cAdminAuthService.removeAdminAuthGrpDtl( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveAdminAuthGrpDtlDTO);
    }


}
