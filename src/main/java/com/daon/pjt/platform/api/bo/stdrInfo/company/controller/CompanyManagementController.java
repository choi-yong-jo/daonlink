package com.daon.pjt.platform.api.bo.stdrInfo.company.controller;

import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyChangeHistoryDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.req.ReqSaveCompanyDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyChangeHistoryListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyDetailDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanyListDTO;
import com.daon.pjt.platform.api.bo.stdrInfo.company.dto.res.ResCompanySaveDTO;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * CompanyManagementController.java
 * 기준정보 관리 > 업체 관리 화면용 api Controller
 *
 * @author 황인휘
 * @since 2025-10-15
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-10-15	황인휘				최초 작성 - Sample 코드
 * </pre>
 */
@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiCompanyController")
@RequestMapping(value = "/api/companyMng")
public class CompanyManagementController {

    /**
     * 기준정보 관리 > 업체 관리 > 조회
     * 업체 목록 조회
     * @param cReqCompanyListDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getCompanyManageList")
    @Operation(summary = "업체 목록 조회", description = "")
    public ResCompanyListDTO getCompanyManageList(@Valid @RequestBody ReqCompanyListDTO cReqCompanyListDTO) throws Exception {
        return new ResCompanyListDTO();
    }

    /**
     * 기준정보 관리 > 업체 관리 > 등록/수정
     * 업체 등록/수정 처리
     * @param cReqSaveCompanyDTO
     * @return
     * @throws Exception
     */
    @Operation(summary = "업체정보 등록 및 수정", description = "")
    @PostMapping(value = "/saveCompanyMng")
    public ResCompanySaveDTO saveCompanyMng(@Valid @RequestBody ReqSaveCompanyDTO cReqSaveCompanyDTO) throws Exception {
        return new ResCompanySaveDTO();
    }

    /**
     * 기준정보 관리 > 업체 관리 > 상세 조회
     * 업체 상세 조회
     * @param cReqCompanyDetailDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getCompanyDetail")
    @Operation(summary = "업체 상세 조회", description = "업체 상세 조회")
    public ResCompanyDetailDTO getAdminDetail(@Valid @RequestBody ReqCompanyDetailDTO cReqCompanyDetailDTO) throws Exception {
        return new ResCompanyDetailDTO();
    }

    /**
     * 기준정보 관리 > 업체 관리 > 변경 이력 조회
     * 변경 이력 목록 조회
     * @param cReqCompanyChangeHistoryDTO
     * @return
     * @throws Exception
     */
    @PostMapping(value = "/getCompanyUpdateHistoryList")
    @Operation(summary = "업체 변경 이력 목록 조회", description = "")
    public ResCompanyChangeHistoryListDTO getCompanyUpdateHistoryList(@Valid @RequestBody ReqCompanyChangeHistoryDTO cReqCompanyChangeHistoryDTO) throws Exception {
        return new ResCompanyChangeHistoryListDTO();
    }

}