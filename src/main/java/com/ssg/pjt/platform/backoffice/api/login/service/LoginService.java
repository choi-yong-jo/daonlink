package com.ssg.pjt.platform.backoffice.api.login.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface LoginService {

    /**
     * 로그인 처리
     * @param request
     * @param response
     * @param pMap
     * @return
     */
    Map<String, Object> loginProcess(HttpServletRequest request, HttpServletResponse response, Map<String, Object> pMap);

}
