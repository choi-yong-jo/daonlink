package com.ssg.pjt.platform.backoffice.api.system.commonCode.controller;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeDtlDTO;
import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.*;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.service.CommonCodeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @Operation(summary = "공통코드목록 조회", description = "공통코드목록 조회")
    public ResCommonCodeDTO getCommonCodeList(HttpServletRequest request, HttpServletResponse response, HttpSession session
                                                    ,@Valid @RequestBody SrchCommonCodeDTO cSrchCommonCodeDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {

        log.info("cApiHeaderDTO {} ", cApiHeaderDTO);
        return commonCodeService.getCommonCodeList(cSrchCommonCodeDTO);
    }

    /**
     * 공통 코드 마스터 - 목록 조회
     */
    @PostMapping(value = "/getCommonCodeMasterList")
    @Operation(summary = "공통코드 마스터 목록 조회", description = "공통코드 마스터 목록 조회")
    public ResCommonCodeDTO getCommonCodeMasterList(@Valid @RequestBody SrchCommonCodeDTO srchCommonCodeDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        String sOperation = LogUtils.getOperation( CommonCodeController.class, "getCommonCodeMasterList");
        log.info(sOperation + "srchCommonCodeDTO {} ", srchCommonCodeDTO);
        return commonCodeService.getCommonCodeMasterList(srchCommonCodeDTO);

    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Operation(summary = "[공통 코드 마스터 - 단건 조회]", description = "")
    @PostMapping(value = "/getCommonCodeMaster")
    public ResCommonCodeDTO getCommonCodeMaster(@Valid @RequestBody SrchCommonMst pSrchCommonMst, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return commonCodeService.getCommonCodeMaster(pSrchCommonMst.getSrchCommCdGrpUuid());
    }

    /**
     * 공통 코드 마스터 - 단건 조회
     */
    @Operation(summary = "[공통 코드 마스터 - 단건 조회]", description = "")
    @PostMapping(value = "/getCommonCode")
    public ResCommonCodeDTO getCommonCode(@Valid @RequestBody SrchCommonDtlDTO pSrchCommonDtlDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return commonCodeService.getCommonCodeDetail(pSrchCommonDtlDTO.getSrchCommCdGrpUuid(), pSrchCommonDtlDTO.getSrchCommCdDtlUuid());
    }

    /**
     * 공통 코드 마스터 - 저장(추가/수정)
     */
    @Operation(summary = "[공통 코드 마스터 - 저장(추가/수정)]", description = "")
    @PostMapping("/saveCommonCodeMaster")
    public ResCommonCodeDTO saveCommonCodeMaster(HttpServletRequest request
    , @Valid @RequestBody ReqCommonCodeMstDTO pReqCommonCodeMstDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO) throws Exception {
       return commonCodeService.saveCommonCodeMaster( cApiHeaderDTO.getHdrAdminUuid(), pReqCommonCodeMstDTO );
    }

    @Operation(summary = "공통코드상세목록", description = "공통코드상세목록조회")
    @PostMapping(value = "/getCommonCodeDetailList")
    public ResCommonCodeDTO getCommonCodeDetailList(HttpServletRequest request, HttpServletResponse response, HttpSession session
            ,@Valid @RequestBody SrchCommonCodeDTO cSrchCommonCodeDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {

        return commonCodeService.getCommonCodeDetailList(cSrchCommonCodeDTO);
    }



    /**
     * 공통 코드 - 저장(추가/수정)
     */
    @Operation(summary = "[공통 코드 - 저장(추가/수정)]", description = "")
    @PostMapping("/saveCommonCode")
    public ResCommonCodeDTO saveCommonCode(HttpServletRequest request
            ,@Valid @RequestBody ReqCommonCodeDtlDTO pReqCommonCodeDtlDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {

        return commonCodeService.saveCommonCodeDetail( cApiHeaderDTO.getHdrAdminUuid(), pReqCommonCodeDtlDTO );
    }

    /**
     * 공통 코드 - 공통코드 마스터 삭제
     */
    @Operation(summary = "[공통 코드 - 공통코드 마스터 삭제]", description = "")
    @PostMapping("/removeCommonCodeMasterList")
    public ResCommonCodeDTO removeCommonCodeMasterList(HttpServletRequest request
            ,@Valid @RequestBody ReqRemoveCommCdDTO pReqRemoveCommCdDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return commonCodeService.removeCommonCodeMaster(cApiHeaderDTO.getHdrAdminUuid(), pReqRemoveCommCdDTO);
    }

    /**
     * 공통 코드 - 공통코드 상세 삭제
     */
    @Operation(summary = "[공통 코드 - 공통코드 상세 삭제]", description = "")
    @PostMapping("/removeCommonCodeList")
    public ResCommonCodeDTO removeCommonCodeList(HttpServletRequest request
            ,@Valid @RequestBody ReqRemoveCommCdDTO pReqRemoveCommCdDTO, @RequestBody ApiHeaderDTO cApiHeaderDTO ) throws Exception {
        return commonCodeService.removeCommonCodeDetail(cApiHeaderDTO.getHdrAdminUuid(), pReqRemoveCommCdDTO);
    }







}