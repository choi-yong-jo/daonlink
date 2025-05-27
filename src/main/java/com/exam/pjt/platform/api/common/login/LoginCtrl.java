package com.exam.pjt.platform.api.common.login;

import com.exam.pjt.core.api.constant.ResultCode;
import com.exam.pjt.core.exception.ValidationCheckException;
import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.platform.api.common.login.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "API_LoginCtrl")
@RequestMapping(value = "/api/1.0.0/login")
public class LoginCtrl {

    private final LoginService cLoginService;

    @PostMapping("/loginProc")
    public Map<String, Object> signInProcess(HttpServletRequest reqeust, HttpServletResponse response, HttpSession session) throws Exception {

        String reqBody = ConvertUtils.convertToString(reqeust.getInputStream());
        Map<String, Object> reqMap = ConvertUtils.convertToMap(reqBody);


        log.info( "### reqMap " +  reqMap );
        log.info( "### reqMap " +  reqMap.get("userId") );
        log.info( "### reqMap " +  reqMap.get("userPw") );
        String sUuserId = StringUtils.nullToBlank(reqMap.get("userId"));
        String sUserPw = StringUtils.nullToBlank(reqMap.get("userPw"));

        if ( StringUtils.isNull( sUuserId ) )
            throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);

        if ( StringUtils.isNull( sUserPw ) )
            throw new ValidationCheckException(ResultCode.E9100, ResultCode.E9100_MSG);

        Map<String, Object> pMap = new HashMap<>();
        pMap.put("loginId", sUuserId);
        pMap.put("passwd", sUserPw);

        return cLoginService.loginProcess(response, pMap);
    }


}