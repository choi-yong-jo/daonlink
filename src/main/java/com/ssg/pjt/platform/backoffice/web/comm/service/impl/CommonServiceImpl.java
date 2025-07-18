package com.ssg.pjt.platform.backoffice.web.comm.service.impl;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.AuthMenuMppDTO;
import com.ssg.pjt.biz.dto.CommonCodeDTO;
import com.ssg.pjt.platform.backoffice.web.comm.mapper.CommonMapper;
import com.ssg.pjt.platform.backoffice.web.comm.service.CommonService;
import com.ssg.pjt.core.utils.CookieUtils;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class CommonServiceImpl implements CommonService {

    @Autowired
    CommonMapper commonMapper;

    /**
     * 공통코드 목록 조회
     * @param params
     * @return
     * @throws Exception
     */
    @Override
    public List<CommonCodeDTO> getCommonCodeList(Map<String, Object> params) throws Exception {
        return commonMapper.selectCommonCodeList(params);
    }

    /**
     * 화면 권한별 버튼 YN 여부 조회
     * @param params
     * @return
     * @throws Exception
     */
    @Override
    public AuthMenuMppDTO getPageAuthBtnYn(HttpServletRequest request, Map<String, Object> params) throws Exception {
        AdminMstDTO adminMstDTO = CookieUtils.getLoginUserInfo(request);
        params.put("srchAdminUuid", adminMstDTO.getAdminUuid());
        return commonMapper.selectPageAuthBtnYn(params);
    }

}
