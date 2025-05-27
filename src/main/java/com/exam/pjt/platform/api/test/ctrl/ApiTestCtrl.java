package com.exam.pjt.platform.api.test.ctrl;

import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.logs.LogUtils;
import com.exam.pjt.platform.api.commoncode.controller.CommonCodeController;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * 공통코드 Controller
 *
 */
@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping( value = "/api/1.0.0/test" )
public class ApiTestCtrl {

    /**
     *
     * @param reqeust
     * @param response
     * @return
     * @throws Exception
     */
    @PostMapping( value = "/test" )
    public Map<String, Object> test(HttpServletRequest reqeust , HttpServletResponse response ) throws Exception
    {
        String sOperation = LogUtils.getOperation(CommonCodeController.class, "test");

        Map<String, Object> mResult = new HashMap<>();
        String reqBody = ConvertUtils.convertToString( reqeust.getInputStream() );
        Map<String, Object> reqMap = ConvertUtils.convertToMap( reqBody );

        mResult.put("ResultCode", "0000");
        mResult.put("ResultMsg", "정상");

        return mResult;
    }
}
