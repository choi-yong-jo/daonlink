package com.ssg.pjt.platform.backoffice.web.comm.service;

import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Map;

public interface CommonService {

    /**
     * 공통코드 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    List<CommonCodeDTO> getCommonCodeList(Map<String, Object> params) throws Exception;

    /**
     * 화면 권한별 버튼 YN 여부 조회
     * @param params
     * @return
     * @throws Exception
     */
    AuthMenuMppDTO getPageAuthBtnYn(HttpServletRequest request, Map<String, Object> params) throws Exception;

}
