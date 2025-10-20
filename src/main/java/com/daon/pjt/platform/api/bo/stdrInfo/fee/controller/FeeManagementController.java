package com.daon.pjt.platform.api.bo.stdrInfo.fee.controller;

import com.daon.pjt.core.config.api.dto.ApiHeaderDTO;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqSaveFeeDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeSaveDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.service.FeeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * FeeManagementController.java
 * 기준정보 관리 > 수수료 관리 화면용 api Controller
 *
 * @author 황인휘
 * @version 1.0
 * @see <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	황인휘				최초 작성 - Sample 코드
 * </pre>
 * @since 2025-10-16
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiFeeController")
@RequestMapping(value = "/api/feeMng")
public class FeeManagementController {

    private final FeeService feeService;

    /**
     * 기준정보 관리 > 수수료 관리 > 조회
     * 업체 목록 조회
     *
     * @param reqFeeListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeManageList")
    @Operation(summary = "수수료 목록 조회", description = "")
    public ResFeeListDTO getFeeManageList(@Valid @RequestBody ReqFeeListDTO reqFeeListDTO) throws Exception {
        return feeService.getFeeManageList(reqFeeListDTO);
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 등록/수정
     * 업체 등록/수정 처리
     *
     * @param reqSaveFeeDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "수수료 등록 및 수정", description = "")
    @PostMapping(value = "/saveFeeMng")
    public ResFeeSaveDTO saveFeeMng(HttpServletRequest request, @Valid @RequestBody ReqSaveFeeDTO reqSaveFeeDTO) throws Exception {
        ApiHeaderDTO apiHeaderDTO = RequestUtils.getRequestHeaderData(request);
        return feeService.saveFeeMng(apiHeaderDTO.getHdrAdminUuid(), reqSaveFeeDTO);
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 상세 조회
     * 수수료 상세 조회
     *
     * @param reqFeeDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeDetail")
    @Operation(summary = "수수료 상세 조회", description = "")
    public ResFeeDetailDTO getFeeDetail(@Valid @RequestBody ReqFeeDetailDTO reqFeeDetailDTO) throws Exception {
        return feeService.getFeeDetail(reqFeeDetailDTO);
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 이력 조회
     * 변경 이력 목록 조회
     *
     * @param reqFeeHistoryDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeHistoryList")
    @Operation(summary = "수수료 이력 목록 조회", description = "")
    public ResFeeHistoryListDTO getFeeHistoryList(@Valid @RequestBody ReqFeeHistoryDTO reqFeeHistoryDTO) throws Exception {
        return feeService.getFeeHistoryList(reqFeeHistoryDTO);
    }

}