package com.ssg.pjt.api.service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Date;
import java.util.Map;


@Service
public interface InterfaceLogService {

    /**
     * 인터페이스 로그저장
     * @param
     * @return
     */
    void saveLog(HttpServletRequest request, HttpServletResponse response, String transactionId, Date startDate, String accessTypeCode, String resultCode, String resultMsg, String userId) throws IOException;
}
