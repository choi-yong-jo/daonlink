package com.ssg.pjt.bo.login.controller;

import com.ssg.pjt.bo.login.dto.ReqLoginDTO;
import com.ssg.pjt.bo.login.dto.ResLoginDTO;
import com.ssg.pjt.bo.login.service.LoginService;
import com.ssg.pjt.core.api.constant.ResultCode;
import com.ssg.pjt.core.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOffice")
public class LoginController{
    
    @Autowired
    private final LoginService loginService;

    /**
     * 로그인 화면 호출
     * @return
     * @throws Exception
     */
    @RequestMapping( value = "/index" )
    public ModelAndView index() throws Exception {
        return new ModelAndView("login");
    }

    /**
     * 로그인 프로세스
     * @param loginDto
     * @param request
     * @param response
     * @param session
     * @return
     * @throws Exception
     */
    @Operation(summary = "로그인", description = "로그인")
    @PostMapping("/api/1.0.0/login/loginProc")
    @ResponseBody
    public ResponseEntity<ResLoginDTO> signInProcess(
            @RequestBody ReqLoginDTO loginDto,
            HttpServletRequest request,
            HttpServletResponse response,
            HttpSession session) throws Exception {


        log.info("### 로그인 요청: {}", loginDto);

        if (StringUtils.isBlank(loginDto.getSUserId()) || StringUtils.isBlank(loginDto.getSUserPw())) {
            throw new ValidationCheckException(ResultCode.E9100, "아이디 또는 비밀번호가 비어 있습니다.");
        }

        Map<String, Object> pMap = new HashMap<>();
        pMap.put("loginId", loginDto.getSUserId());
        pMap.put("passwd", loginDto.getSUserPw());

        Map<String, Object> result = loginService.loginProcess(response, pMap);
        String accessToken = StringUtils.nullToBlank(result.get("accessToken"));

        ResLoginDTO res = new ResLoginDTO();
        res.setAccessToken(accessToken);
        res.setResultCode("0000");
        res.setResultMsg("성공");

        return ResponseEntity.ok(res);
    }

}