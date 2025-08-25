package com.ssg.pjt.platform.backoffice.api.common.login.service;

import com.ssg.pjt.platform.backoffice.api.common.login.dto.req.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.res.ResLoginDTO;
import jakarta.servlet.http.HttpServletResponse;

public interface LoginService {

    /**
     * 로그인 처리
     * @param cReqLoginDTO
     * @param response
     * @return
     */
    ResLoginDTO loginProcess( HttpServletResponse response, ReqLoginDTO cReqLoginDTO) throws Exception;

}
