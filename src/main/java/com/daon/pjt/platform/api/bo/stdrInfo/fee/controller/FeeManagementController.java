package com.daon.pjt.platform.api.bo.stdrInfo.fee.controller;

import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.req.ReqSaveFeeDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.fee.dto.res.ResFeeSaveDTO;
import io.swagger.v3.oas.annotations.Operation;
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
 * @since 2025-10-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-16	황인휘				최초 작성 - Sample 코드
 * </pre>
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiFeeController")
@RequestMapping(value = "/api/feeMng")
public class FeeManagementController {

    /**
     * 기준정보 관리 > 수수료 관리 > 조회
     * 업체 목록 조회
     * @param cReqFeeListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeManageList")
    @Operation(summary = "수수료 목록 조회", description = "")
    public ResFeeListDTO getFeeManageList(@Valid @RequestBody ReqFeeListDTO cReqFeeListDTO) throws Exception {
        return new ResFeeListDTO();
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 등록/수정
     * 업체 등록/수정 처리
     * @param cReqSaveFeeDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "수수료 등록 및 수정", description = "")
    @PostMapping(value = "/saveFeeMng")
    public ResFeeSaveDTO saveFeeMng(@Valid @RequestBody ReqSaveFeeDTO cReqSaveFeeDTO) throws Exception {
        return new ResFeeSaveDTO();
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 상세 조회
     * 수수료 상세 조회
     * @param cReqFeeDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeDetail")
    @Operation(summary = "수수료 상세 조회", description = "")
    public ResFeeDetailDTO getFeeDetail(@Valid @RequestBody ReqFeeDetailDTO cReqFeeDetailDTO) throws Exception {
        return new ResFeeDetailDTO();
    }

    /**
     * 기준정보 관리 > 수수료 관리 > 이력 조회
     * 변경 이력 목록 조회
     * @param cReqFeeHistoryDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getFeeHistoryList")
    @Operation(summary = "수수료 이력 목록 조회", description = "")
    public ResFeeHistoryListDTO getFeeHistoryList(@Valid @RequestBody ReqFeeHistoryDTO cReqFeeHistoryDTO) throws Exception {
        return new ResFeeHistoryListDTO();
    }

}