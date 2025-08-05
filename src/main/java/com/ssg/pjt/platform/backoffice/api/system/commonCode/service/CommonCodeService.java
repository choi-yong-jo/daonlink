package com.ssg.pjt.platform.backoffice.api.system.commonCode.service;

import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.ResCommonCodeDTO;
import com.ssg.pjt.platform.backoffice.api.system.commonCode.dto.SrchCommonCodeDTO;
import jakarta.servlet.http.HttpServletRequest;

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

}
