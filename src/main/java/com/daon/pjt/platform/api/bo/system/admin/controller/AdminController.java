package com.daon.pjt.platform.api.bo.system.admin.controller;

import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.platform.api.bo.system.admin.dto.req.*;
import com.daon.pjt.platform.api.bo.system.admin.dto.res.*;
import com.daon.pjt.platform.api.bo.system.admin.service.AdminService;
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

/**
 * AdminController.java
 * 시스템 관리 > 관리자 관리 화면용 api Controller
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
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getMngrManageList")
    @Operation(summary = "관리자 목록 조회", description = "관리자 목록 조회")
    public ResAdminListDTO getMngrManageList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminListDTO cReqAdminListDTO) throws Exception {
        return cAdminService.getAdminList(cReqAdminListDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 수정
     * 관리자 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cReqAdminDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getAdminDetail")
    @Operation(summary = "관리자 상세 조회", description = "관리자 상세 조회")
    public ResAdminDetailDTO getAdminDetail(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminDetailDTO cReqAdminDetailDTO) throws Exception {
        return cAdminService.getAdminDetail(cReqAdminDetailDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정
     * 관리자 등록/수정 처리
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/saveAdminMng")
    public ResAdminSaveDTO saveAdminMng(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqSaveAdminDTO cReqSaveAdminDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );

        return cAdminService.saveAdmin( cApiHeaderDTO.getHdrAdminUuid(), cReqSaveAdminDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 삭제
     * 관리자 삭제 처리
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/removeAdmin")
    public ResAdminRemoveDTO removeAdmin(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqRemoveAdminDTO cReqRemoveAdminDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return cAdminService.removeAdmin( cApiHeaderDTO.getHdrAdminUuid(), cReqRemoveAdminDTO);
    }



    /**
     * 시스템 관리 > 관리자 관리 > 등록/수정 > 로그인ID 중복 검사
     * 로그인ID 중복 검사
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/loginIdCheck")
    public ResAdminCheckDTO loginIdCheck(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminCheckDTO cReqAdminCheckDTO) throws Exception {
        return cAdminService.getAdminLoginIdCheck(cReqAdminCheckDTO);
    }

    /**
     * 시스템 관리 > 관리자 관리 > 조회조건
     * 시스템 관리 > 관리자 관리 > 등록/수정 팝업
     * 관리자 권한 그룹 목록 조회
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 목록 조회", description = "관리자 권한 그룹 목록 조회")
    @PostMapping(value = "/getAdminAuthGrpList")
    public ResAdminAdminAuthGrpListDTO getAdminAuthGrpList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            ) throws Exception {
        return cAdminService.getAdminAuthGrpList();
    }

    /**
     * 시스템 관리 > 관리자 관리 > 조회조건
     * 시스템 관리 > 관리자 관리 > 등록/수정 팝업
     * 관리자 권한 그룹 상세 목록 조회
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "관리자 권한 그룹 상세 목록 조회", description = "관리자 권한 그룹 상세 목록 조회")
    @PostMapping(value = "/getAdminAuthGrpDtlList")
    public ResAdminAdminAuthGrpDtlListDTO getAdminAuthGrpDtlList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqAdminAdminAuthGrpDtlListDTO cReqAdminAdminAuthGrpDtlListDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return cAdminService.getAdminAuthGrpDtlList(cReqAdminAdminAuthGrpDtlListDTO);
    }



}
