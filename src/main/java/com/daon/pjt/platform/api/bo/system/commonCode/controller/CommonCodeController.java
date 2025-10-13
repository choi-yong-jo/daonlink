package com.daon.pjt.platform.api.bo.system.commonCode.controller;

import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.req.*;
import com.daon.pjt.platform.api.bo.system.commonCode.dto.res.*;
import com.daon.pjt.platform.api.bo.system.commonCode.service.CommonCodeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiCommonCodeController")
@RequestMapping(value = "/api/commonCode")
public class CommonCodeController {

    private final CommonCodeService commonCodeService;

    /**
     * 공통 코드 마스터 - 목록 조회
     */
    @PostMapping(value = "/getCommonCodeGrpList")
    @Operation(summary = "공통코드 마스터 목록 조회", description = "공통코드 마스터 목록 조회")
    public ResCommonCodeGrpListDTO getCommonCodeGrpList(@Valid @RequestBody ReqCommonCodeGrpListDTO cReqCommonCodeGrpListDTO) throws Exception {
        String sOperation = LogUtils.getOperation( CommonCodeController.class, "getCommonCodeGrpList");
        log.info(sOperation + "cReqCommonCodeGrpListDTO {} ", cReqCommonCodeGrpListDTO);
        return commonCodeService.getCommonCodeGrpList(cReqCommonCodeGrpListDTO);

    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Operation(summary = "[공통 코드 마스터 - 단건 조회]", description = "")
    @PostMapping(value = "/getCommonCodeGrp")
    public ResCommonCodeGrpDTO getCommonCodeGrp(@Valid @RequestBody ReqCommonCodeGrpDTO pReqCommonCodeGrpDTO) throws Exception {
        return commonCodeService.getCommonCodeGrp(pReqCommonCodeGrpDTO);
    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Operation(summary = "[공통 코드 마스터 - 단건 조회]", description = "")
    @PostMapping(value = "/getCommonCodeGrpDtl")
    public ResCommonCodeGrpDtlDTO getCommonCodeGrpDtl(@Valid @RequestBody ReqCommonCodeGrpDtlDTO pReqCommonCodeGrpDtlDTO ) throws Exception {
        return commonCodeService.getCommonCodeGrpDtl(pReqCommonCodeGrpDtlDTO);
    }

    /**
     * 공통 코드 마스터 - 저장(추가/수정)
     */
    @Operation(summary = "[공통 코드 마스터 - 저장(추가/수정)]", description = "")
    @PostMapping("/saveCommonCodeGrp")
    public ResSaveCommonCodeGrpDTO saveCommonCodeGrp(HttpServletRequest request
    , @Valid @RequestBody ReqSaveCommonCodeGrpDTO pReqSaveCommonCodeGrpDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
       return commonCodeService.saveCommonCodeGrp( cApiHeaderDTO.getHdrAdminUuid(), pReqSaveCommonCodeGrpDTO );
    }


    /**
     * 시스템 관리 > 공통 코드 관리
     * 공통코드 상세 목록 조회
     * @param request
     * @param response
     * @param session
     * @param cReqCommonCodeGrpDtlListDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "공통코드상세목록조회", description = "공통코드상세목록조회")
    @PostMapping(value = "/getCommonCodeGrpDtlList")
    public ResCommonCodeGrpDtlListDTO getCommonCodeGrpDtlList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqCommonCodeGrpDtlListDTO cReqCommonCodeGrpDtlListDTO ) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return commonCodeService.getCommonCodeGrpDtlList(cReqCommonCodeGrpDtlListDTO);
    }



    /**
     * 공통 코드 - 저장(추가/수정)
     */
    @Operation(summary = "공통코드그룹상세 저장(등록/수정)", description = "")
    @PostMapping("/saveCommonCode")
    public ResSaveCommonCodeGrpDtlDTO saveCommonCodeGrpDtl(HttpServletRequest request
            , @Valid @RequestBody ReqSaveCommonCodeGrpDtlDTO pReqSaveCommonCodeGrpDtlDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return commonCodeService.saveCommonCodeGrpDtl( cApiHeaderDTO.getHdrAdminUuid(), pReqSaveCommonCodeGrpDtlDTO );
    }

    /**
     * 공통 코드 - 공통코드 마스터 삭제
     */
    @Operation(summary = "공통코드그룹삭제", description = "")
    @PostMapping("/removeCommonCodeGrp")
    public ReqRemoveCommonCodeGrpDTO removeCommonCodeGrp(HttpServletRequest request
            , @Valid @RequestBody ReqRemoveCommonCodeGrpDTO pReqRemoveCommonCodeGrpDTO) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return commonCodeService.removeCommonCodeGrp(cApiHeaderDTO.getHdrAdminUuid(), pReqRemoveCommonCodeGrpDTO);
    }

    /**
     * 공통 코드 - 공통코드 상세 삭제
     */
    @Operation(summary = "공통코드그룹상세삭제", description = "")
    @PostMapping("/removeCommonCodeGrpDtl")
    public ResRemoveCommonCodeGrpDtlDTO removeCommonCodeGrpDtl(HttpServletRequest request
            , @Valid @RequestBody ReqRemoveCommCodeGrpDtlDTO pReqRemoveCommCodeGrpDtlDTO ) throws Exception {
        ApiHeaderDTO cApiHeaderDTO = RequestUtils.getRequestHeaderData( request );
        return commonCodeService.removeCommonCodeGrpDtl(cApiHeaderDTO.getHdrAdminUuid(), pReqRemoveCommCodeGrpDtlDTO);
    }







}