package com.daon.pjt.platform.api.bo.common.login.service;

import com.daon.pjt.platform.api.bo.common.login.dto.req.ReqLoginDTO;
import com.daon.pjt.platform.api.bo.common.login.dto.res.ResLoginDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface LoginService {

    /**
     * 로그인 처리
     * @param cReqLoginDTO
     * @param response
     * @return
     */
    ResLoginDTO loginProcess(HttpServletRequest request, HttpServletResponse response, ReqLoginDTO cReqLoginDTO) throws Exception;

}
