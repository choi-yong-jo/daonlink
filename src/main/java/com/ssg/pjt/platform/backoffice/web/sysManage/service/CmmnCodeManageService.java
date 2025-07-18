package com.ssg.pjt.platform.backoffice.web.sysManage.service;

import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.biz.dto.CommonCodeMasterDTO;
import com.ssg.pjt.biz.dto.SrchCommonCodeMasterDTO;

import java.util.List;

/**
 * 공통 코드 관리
 */
public interface CmmnCodeManageService {

    /**
     * 공통 코드 마스터 단건 조회
     */
    CommonCodeMasterDTO getCommonCodeMaster(String commCdGrpUuid);

    /**
     * 공통 코드 단건 조회
     */
    List<CommonCodeDTO> getCommonCodes(String commCdGrpUuid);

    /**
     * 공통 코드 마스터 목록 조회
     */
    List<CommonCodeMasterDTO> getCommonCodeMasters(SrchCommonCodeMasterDTO srchCommonCodeMasterDTO);

    /**
     * 공통 코드 마스터 추가
     */
    void addCommonCodeMaster(CommonCodeMasterDTO commonCodeMasterDTO);

    /**
     * 공통 코드 추가/수정 일괄 처리
     */
    void saveCommonCodes(List<CommonCodeDTO> commonCodeDTOs);

    /**
     * 공통 코드 추가/수정 단건 처리
     */
    void saveCommonCode(CommonCodeDTO commonCodeDTO);

    /**
     * 공통 코드 마스터 수정
     */
    void updateCommonCodeMasters(CommonCodeMasterDTO commonCodeMasterDTO);

    /**
     * 공통 코드 마스터 일괄 삭제
     * - 관련 하위 공통 코드도 함께 삭제
     */
    void deleteCommonCodeMasters(List<String> commCdGrpUuids, String modrUuid);

    /**
     * 공통 코드 일괄 삭제
     */
    void deleteCommonCodes(List<String> commCdDtlUuids, String modrUuid);
}
