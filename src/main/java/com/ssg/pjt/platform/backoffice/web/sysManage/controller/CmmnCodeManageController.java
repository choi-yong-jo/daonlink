package com.ssg.pjt.platform.backoffice.web.sysManage.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssg.pjt.biz.dto.*;
import com.ssg.pjt.platform.backoffice.web.sysManage.service.CmmnCodeManageService;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.BadRequestException;
import com.ssg.pjt.core.utils.CookieUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;
import java.util.Map;

/**
 * 공통 코드 관리
 */
@Slf4j
@Controller
public class CmmnCodeManageController {

    @Autowired
    private CmmnCodeManageService cmmnCodeManageService;

    /**
     * 화면 호출
     */
    @RequestMapping(value = "/view/sysManage/cmmnCodeManage/page")
    public ModelAndView viewPage() throws Exception {
        return new ModelAndView("pages/sysManage/cmmnCodeManage");
    }

    /**
     * 공통 코드 마스터 단건 조회
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/cmmnCodeManage/getCommonCodeMaster")
    public CommonCodeMasterDTO getCommonCodeMaster(@RequestBody Map<String, String> params) {
        String commCdGrpUuid = params.getOrDefault("commCdGrpUuid", "");
        if (commCdGrpUuid.isEmpty()) {
            throw new BadRequestException(ResultCode.E9100, "마스터 코드가 없습니다. commCdGrpUuid is required.");
        }

        return cmmnCodeManageService.getCommonCodeMaster(commCdGrpUuid);
    }

    /**
     * 공통 코드 목록 조회
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/cmmnCodeManage/getCommonCodeList")
    public Map<String, Object> getCommonCodes(@RequestParam(value = "commCdGrpUuid", defaultValue = "") String commCdGrpUuid) {
        if (commCdGrpUuid.isEmpty()) {
            throw new BadRequestException(ResultCode.E9100, "마스터 코드가 존재하지 않습니다. commCdGrpUuid: " + commCdGrpUuid);
        }

        List<CommonCodeDTO> commonCodes = cmmnCodeManageService.getCommonCodes(commCdGrpUuid);
        return Map.of("rows", commonCodes);
    }

    /**
     * 공통 코드 마스터 목록 조회
     */
    @ResponseBody
    @RequestMapping(value = "/api/bo/sysManage/cmmnCodeManage/srchCommonCodeMasterList")
    public Map<String, Object> srchCommonCodeMasterList(@RequestParam(value = "commCdGrpId", required = false, defaultValue = "") String commCdGrpId,
                                                        @RequestParam(value = "commCdGrpNm", required = false, defaultValue = "") String commCdGrpNm) {

        SrchCommonCodeMasterDTO srchCommonCodeMasterDTO = SrchCommonCodeMasterDTO.builder()
                .commCdGrpId(commCdGrpId)
                .commCdGrpNm(commCdGrpNm)
                .build();

        List<CommonCodeMasterDTO> commonCodeMasters = cmmnCodeManageService.getCommonCodeMasters(srchCommonCodeMasterDTO);

        return Map.of("rows", commonCodeMasters);
    }

    /**
     * 공통 코드 마스터 추가
     */
    @ResponseBody
    @RequestMapping("/api/bo/sysManage/cmmnCodeManage/addCommonCodeMaster")
    public void addCommonCodeMaster(@RequestBody CommonCodeMasterDTO commonCodeMasterDTO,
                                    HttpServletRequest request) {
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
        commonCodeMasterDTO.setCrtrUuid(loginUser.getAdminUuid());
        commonCodeMasterDTO.setModrUuid(loginUser.getAdminUuid());

        cmmnCodeManageService.addCommonCodeMaster(commonCodeMasterDTO);
    }

    /**
     * 공통 코드 추가/수정 일괄 처리
     */
    @ResponseBody
    @RequestMapping("/api/bo/sysManage/cmmnCodeManage/saveCommonCodes")
    public void saveCommonCodes(@RequestBody Map<String, Object> params,
                                HttpServletRequest request) {
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> upsertList = (List<Map<String, Object>>) params.get("gridList");
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
        ObjectMapper objectMapper = new ObjectMapper();

        List<CommonCodeDTO> CommonCodeDTOs = upsertList.stream()
                .map(item -> {
                    CommonCodeDTO commonCodeDTO = objectMapper.convertValue(item, CommonCodeDTO.class);
//                    commonCodeDTO.setCrtrUuid(loginUser.getAdminUuid());
//                    commonCodeDTO.setModrUuid(loginUser.getAdminUuid());
                    return commonCodeDTO;
                })
                .toList();

        cmmnCodeManageService.saveCommonCodes(CommonCodeDTOs);
    }

    /**
     * 공통 코드 마스터 수정
     */
    @ResponseBody
    @RequestMapping("/api/bo/sysManage/cmmnCodeManage/updateCommonCodeMaster")
    public void updateCommonCodeMaster(@RequestBody CommonCodeMasterDTO commonCodeMasterDTO,
                                       HttpServletRequest request) {
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);
        commonCodeMasterDTO.setCrtrUuid(loginUser.getAdminUuid());
        commonCodeMasterDTO.setModrUuid(loginUser.getAdminUuid());

        cmmnCodeManageService.updateCommonCodeMasters(commonCodeMasterDTO);
    }

    /**
     * 공통 코드 마스터 일괄 삭제
     */
    @ResponseBody
    @RequestMapping("/api/bo/sysManage/cmmnCodeManage/deleteCommonCodeMasterList")
    public void deleteCommonCodeMasterList(@RequestBody Map<String, Object> params,
                                           HttpServletRequest request) {
        @SuppressWarnings("unchecked")
        List<String> commCdGrpUuids = (List<String>) params.get("commCdGrpUuids");
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);

        cmmnCodeManageService.deleteCommonCodeMasters(commCdGrpUuids, loginUser.getAdminUuid());
    }

    /**
     * 공통 코드 일괄 삭제
     */
    @ResponseBody
    @RequestMapping("/api/bo/sysManage/cmmnCodeManage/deleteCommonCodeList")
    public void deleteCommonCodeList(@RequestBody Map<String, Object> params,
                                     HttpServletRequest request) {
        @SuppressWarnings("unchecked")
        List<String> commCdDtlUuids = (List<String>) params.get("commCdDtlUuids");
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);

        cmmnCodeManageService.deleteCommonCodes(commCdDtlUuids, loginUser.getAdminUuid());
    }
}
