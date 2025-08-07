package com.ssg.pjt.platform.backoffice.api.system.commonCode.service;

import com.ssg.pjt.biz.common.commonCode.dto.BizCommonCodeMstDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.ResCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;

import java.util.List;
import java.util.Map;

public interface CommonCodeService {

    /**
     * 공통코드 목록 조회
     * @param cSrchCommonCodeDTO
     * @return ResCommonCodeDTO
     * @throws Exception
     */
    ResCommonCodeDTO getCommonCodeList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception;

    /**
     * 공통 코드 마스터 - 목록 조회
     * @param cSrchCommonCodeDTO
     * @return
     * @throws Exception
     */
    List<BizCommonCodeMstDTO> getCommonCodeMasterList(SrchCommonCodeDTO cSrchCommonCodeDTO) throws Exception;

}
