package com.ssg.pjt.platform.backoffice.api.login.service;

import com.ssg.pjt.platform.backoffice.api.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.login.dto.ResLoginDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

@Service
public interface LoginService {

    /**
     * 로그인 처리
     * @param cReqLoginDTO
     * @param response
     * @return
     */
    ResLoginDTO loginProcess( HttpServletResponse response, ReqLoginDTO cReqLoginDTO) throws Exception;

}
