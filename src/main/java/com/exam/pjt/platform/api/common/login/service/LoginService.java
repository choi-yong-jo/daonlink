package com.exam.pjt.platform.api.common.login.service;

import jakarta.servlet.http.HttpServletResponse;

import java.util.Map;

public interface LoginService {

    /**
     * 로그인 처리
     * @param pMap
     * @return
     */
    public Map<String, Object> loginProcess(HttpServletResponse response, Map<String, Object> pMap );

}
