package com.ssg.pjt.bo.login.controller;

import com.ssg.pjt.bo.login.dto.ResLoginDTO;
import com.ssg.pjt.bo.login.service.LoginService;
import com.ssg.pjt.core.utils.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletResponse;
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
     * @param response
     * @return
     * @throws Exception
     */
    @Operation(summary = "로그인", description = "로그인")
    @PostMapping("/api/1.0.0/login/loginProc")
    @ResponseBody
    public ResponseEntity<ResLoginDTO> signInProcess(@RequestBody Map<String, Object> params, HttpServletResponse response) throws Exception {
        Map<String, Object> result = loginService.loginProcess(response, params);
        String accessToken = StringUtils.nullToBlank(result.get("accessToken"));

        ResLoginDTO res = new ResLoginDTO();
        res.setAccessToken(accessToken);

        return ResponseEntity.ok(res);
    }

}