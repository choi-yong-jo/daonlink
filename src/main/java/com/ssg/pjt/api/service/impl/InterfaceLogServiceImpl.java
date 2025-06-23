package com.ssg.pjt.api.service.impl;

import com.ssg.pjt.api.dto.InterfaceLogDTO;
import com.ssg.pjt.api.service.InterfaceLogService;
import com.ssg.pjt.biz.jdbc.oracle.mapper.InterfaceLogMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Slf4j
@Service
public class InterfaceLogServiceImpl implements InterfaceLogService {

    @Autowired
    InterfaceLogMapper interfaceLogMapper;

    /**
     *
     */
    @Override
    public void saveLog(HttpServletRequest request, HttpServletResponse response, String transactionId, Date startDate, String accessTypeCode, String resultCode, String resultMsg, String userId) throws IOException {

        InterfaceLogDTO logDTO = new InterfaceLogDTO();
        logDTO.setTransactionId(transactionId);
        logDTO.setApiTypCd(request.getMethod());
        logDTO.setUrl(request.getRequestURL().toString());
        logDTO.setUserAgent(request.getHeader("user-agent"));

        logDTO.setRqstDttm(startDate);

        JSONObject joReq = new JSONObject();

        request.getHeaderNames().asIterator()
                .forEachRemaining(headerName -> joReq.put(headerName,request.getHeader(headerName)));

        logDTO.setRqstHdrVal(joReq.toJSONString());

        String reqPayload = new String(request.getInputStream().readAllBytes(), StandardCharsets.UTF_8);

        logDTO.setRqstPayload(reqPayload);

        Date now = new Date();
        logDTO.setRspsDttm(now);

        JSONObject joRes = new JSONObject();
        response.getHeaderNames()
                .forEach(headerName -> joRes.put(headerName,request.getHeader(headerName)));

        logDTO.setRspsHdrVal(joRes.toJSONString());

        String resPayload = response.getOutputStream().toString();
        logDTO.setRspsPayload(resPayload);
//        System.out.println("resPayload"+resPayload);
        logDTO.setAccessTypCd(accessTypeCode);
        logDTO.setRsltCd(resultCode);
        logDTO.setRsltMsg(resultMsg);
        logDTO.setCrtrUuid(userId);
        logDTO.setModrUuid(userId);

        interfaceLogMapper.insertInterfaceLog(logDTO);
    }


}
