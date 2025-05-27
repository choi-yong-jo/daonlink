package com.exam.pjt.platform.api.commoncode.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.logs.LogUtils;
import com.exam.pjt.platform.api.commoncode.service.CommonCodeService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 공통코드 Controller
 *
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping( value = "/api/1.0.0/system" )
public class CommonCodeController {

    private final CommonCodeService cCommonCodeService;

    /**
     * 공통 코드 그룹 목록 조회
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/commonCodeGrpList" )
    public Map<String, Object> commonGrpCodeList( HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCodeController.class, "commonCodeGrpList");

        String reqBody = ConvertUtils.convertToString( reqeust.getInputStream() );
        Map<String, Object> reqMap = ConvertUtils.convertToMap( reqBody );


        Map<String, Object> mResult = cCommonCodeService.getCommonCodeGrpList( reqMap );
        return mResult;
    }

    /**
     * 공통 코드 그룹 정보 저장한다.
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/saveCommonCodeGrp" )
    public Map<String, Object> saveCommonCodeGrp( HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCodeController.class, "saveCommonCodeGrp");

        Map<String, Object> mResult = new HashMap<>();

        String reqBody = ConvertUtils.convertToString( reqeust.getInputStream() );
        Map<String, Object> reqMap = ConvertUtils.convertToMap( reqBody );

        cCommonCodeService.saveCommonCodeGrpInfo( "test", reqMap );

        return mResult;
    }

    /**
     * 공통코드목록조회
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/commonCodeList" )
    public Map<String, Object> commonCodeList( HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCodeController.class, "commonCodeList");

        String reqBody = ConvertUtils.convertToString( reqeust.getInputStream() );
        Map<String, Object> reqMap = ConvertUtils.convertToMap( reqBody );


        Map<String, Object> mResult = cCommonCodeService.getCommonCodeList( reqMap );
        return mResult;
    }

    /**
     * 공통코드정보저장한다.
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/saveCommonCode" )
    public Map<String, Object> saveCommonCode( HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCodeController.class, "saveCommonCode");

        Map<String, Object> mResult = new HashMap<>();

        String reqBody = ConvertUtils.convertToString( reqeust.getInputStream() );
        Map<String, Object> reqMap = ConvertUtils.convertToMap( reqBody );

        cCommonCodeService.saveCommonCode( "test", reqMap );

        return mResult;
    }



}
