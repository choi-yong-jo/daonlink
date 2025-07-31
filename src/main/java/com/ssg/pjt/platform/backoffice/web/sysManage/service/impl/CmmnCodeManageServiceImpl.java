package com.ssg.pjt.platform.backoffice.web.sysManage.service.impl;

import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.biz.dto.CommonCodeMasterDTO;
import com.ssg.pjt.biz.dto.SrchCommonCodeMasterDTO;
import com.ssg.pjt.biz.jdbc.oracle.mapper.CommonCodeMapper;
import com.ssg.pjt.biz.jdbc.oracle.mapper.CommonCodeMasterMapper;
import com.ssg.pjt.platform.backoffice.web.sysManage.service.CmmnCodeManageService;
import com.ssg.pjt.core.config.exception.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import static com.ssg.pjt.core.config.api.constant.ResultCode.*;

/**
 * 공통 코드 관리
 */
@Service
public class CmmnCodeManageServiceImpl implements CmmnCodeManageService {

    @Autowired
    private CommonCodeMasterMapper commonCodeMasterMapper;
    @Autowired
    private CommonCodeMapper commonCodeMapper;

    /**
     * 공통 코드 마스터 단건 조회
     */
    @Override
    public CommonCodeMasterDTO getCommonCodeMaster(String commCdGrpUuid) {
        CommonCodeMasterDTO commonCodeMasterDTO = commonCodeMasterMapper.selectCommonCodeMasterByUuid(commCdGrpUuid);
        if (commonCodeMasterDTO == null) {
            throw new BadRequestException(E9999, "마스터 코드가 존재하지 않습니다. commCdGrpUuid: " + commCdGrpUuid);
        }
        return commonCodeMasterDTO;
    }

    /**
     * 공통 코드 단건 조회 by 그룹 코드
     */
    @Override
    public List<CommonCodeDTO> getCommonCodes(String commCdGrpUuid) {
        return commonCodeMapper.selectCommonCodesByCommCdGrpUuid(commCdGrpUuid);
    }

    /**
     * 공통 코드 마스터 목록 조회
     */
    @Override
    public List<CommonCodeMasterDTO> getCommonCodeMasters(SrchCommonCodeMasterDTO srchCommonCodeMasterDTO) {
        return commonCodeMasterMapper.selectCommonCodeMasterList(srchCommonCodeMasterDTO);
    }

    /**
     * 공통 코드 마스터 추가
     */
    @Override
    public void addCommonCodeMaster(CommonCodeMasterDTO commonCodeMasterDTO) {
        validateDuplicateCommonCodeMaster(commonCodeMasterDTO);
        commonCodeMasterMapper.insertCommonCodeMaster(commonCodeMasterDTO);
    }

    /**
     * 공통 코드 마스터 수정
     */
    @Override
    public void updateCommonCodeMasters(CommonCodeMasterDTO commonCodeMasterDTO) {
        validateDuplicateCommonCodeMaster(commonCodeMasterDTO);
        commonCodeMasterMapper.updateCommonCodeMaster(commonCodeMasterDTO);
    }

    /**
     * 공통 코드 추가/수정 일괄 처리
     */
    @Override
    public void saveCommonCodes(List<CommonCodeDTO> commonCodeDTOs) {
        if (commonCodeDTOs.isEmpty()) {
            return;
        }
        commonCodeDTOs.forEach(this::saveCommonCode);
    }

    /**
     * 공통 코드 추가/수정 단건 처리
     */
    @Override
    public void saveCommonCode(CommonCodeDTO commonCodeDTO) {
        validateDuplicateCommonCode(commonCodeDTO);
//        if (isNewCommonCode(commonCodeDTO.getCommCdDtlUuid())) {
//            commonCodeMapper.insertCommonCode(commonCodeDTO);
//        } else {
//            commonCodeMapper.updateCommonCode(commonCodeDTO);
//        }
    }

    /**
     * 공통 코드 마스터 일괄 삭제
     * - 관련 하위 코드도 모두 삭제
     * - 삭제 플래그만 수정
     */
    @Override
    public void deleteCommonCodeMasters(List<String> commCdGrpUuids, String modrUuid) {
        commonCodeMasterMapper.updateCommonCodeMastersDelYnByUuids(commCdGrpUuids, modrUuid);
        commonCodeMapper.updateCommonCodesDelYnByCommCdGrpUuids(commCdGrpUuids, modrUuid);
    }

    /**
     * 공통 코드 일괄 삭제
     * - 삭제 플래그만 수정
     */
    @Override
    public void deleteCommonCodes(List<String> commCdDtlUuids, String modrUuid) {
        commonCodeMapper.updateCommonCodesDelYnByUuids(commCdDtlUuids, modrUuid);
    }

    /**
     * 공통 코드 마스터 중복 검증
     */
    private void validateDuplicateCommonCodeMaster(CommonCodeMasterDTO commonCodeMasterDTO) {
        int existingCount = commonCodeMasterMapper.countByCommCdGrpIdOrCommCdGrpNm(
                commonCodeMasterDTO.getCommCdGrpUuid(),
                commonCodeMasterDTO.getCommCdGrpId(),
                commonCodeMasterDTO.getCommCdGrpNm()
        );
        if (existingCount > 0) {
            throw new BadRequestException(E9999, "이미 존재하는 마스터코드 또는 마스터명입니다.");
        }
    }

    /**
     * 공통 코드 중복 검증
     */
    private void validateDuplicateCommonCode(CommonCodeDTO commonCodeDTO) {
//        String commCdGrpUuid = commonCodeDTO.getCommCdGrpUuid();
//        String commCdDtlUuid = commonCodeDTO.getCommCdDtlUuid();
//        String commCd = commonCodeDTO.getCommCd();
//        String commCdNm = commonCodeDTO.getCommCdNm();
//
//        // 중복 검증을 위한 필수값 검증
//        if (commCdGrpUuid == null || commCdDtlUuid == null || commCd == null || commCdNm == null) {
//            throw new BadRequestException(E9100);
//        }
//
//        // 코드, 코드명 중복 검증
//        int existingCount = commonCodeMapper.countByCommCdIdOrCommCdNm(
//                commCdGrpUuid,
//                commCdDtlUuid,
//                commCd,
//                commCdNm
//        );
//        if (existingCount > 0) {
//            throw new BadRequestException(E9999, "이미 존재하는 코드 또는 코드명입니다.");
//        }
    }

    /**
     * 새로 추가해야하는 공통 코드인지 판별
     */
    private boolean isNewCommonCode(String commCdDtlUuid) {
        // 새로 추가할 코드의 임시 commCdDtlUuid 값은 "NEW_"로 시작
        final String newCommonCodePrefix = "NEW_";
        return commCdDtlUuid
                .toUpperCase()
                .startsWith(newCommonCodePrefix);
    }
}
