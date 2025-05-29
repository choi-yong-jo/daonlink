package com.ssg.pjt.bo.login.service;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public interface LoginService {

    /**
     * 로그인 처리
     *
     * @param pMap
     * @return
     */
    public Map<String, Object> loginProcess(HttpServletResponse response, Map<String, Object> pMap);

}
