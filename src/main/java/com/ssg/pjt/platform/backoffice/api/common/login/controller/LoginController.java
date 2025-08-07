package com.ssg.pjt.platform.backoffice.api.common.login.controller;

import com.ssg.pjt.core.config.api.dto.ApiHeaderDTO;
import com.ssg.pjt.core.config.security.constant.SecurityConst;
import com.ssg.pjt.core.utils.RequestUtils;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.ReqLoginDTO;
import com.ssg.pjt.platform.backoffice.api.common.login.dto.ResLoginDTO;
import com.ssg.pjt.platform.backoffice.api.common.login.service.LoginService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.json.JsonObject;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.json.simple.JSONObject;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.function.EntityResponse;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOfficeApiLoginController")
@RequestMapping(value = "/api/login")
public class LoginController {
    
    private final LoginService loginService;

    /**
     * 사용자의 자격 증명을 인증하고 액세스 토큰을 생성하여 로그인 프로세스를 처리합니다.
     *
     * @param cReqLoginDTO   사용자 ID와 비밀번호와 같은 로그인 매개변수를 포함한 DTO
     * @param request  HTTP 서블릿 요청 객체
     * @param response HTTP 서블릿 응답 객체
     * @return 인증에 성공하면 액세스 토큰이 포함된 ResLoginDTO 객체를 담은 ResponseEntity를 반환
     * @throws Exception 로그인 프로세스 중 오류가 발생한 경우
     */
    @Operation(summary = "로그인", description = "로그인")
    @PostMapping("/loginProc")
    public ResLoginDTO signInProcess(HttpServletRequest request, HttpServletResponse response, HttpSession session
            , @Valid @RequestBody ReqLoginDTO cReqLoginDTO) throws Exception {

        String sClientIp = RequestUtils.getClientIp( request );
        log.info("sClientIp:{}", sClientIp);
        String sUserAgent = RequestUtils.getUserAgent( request );
        log.info("sUserAgent:{}", sUserAgent);

        cReqLoginDTO.setClientIp( sClientIp );  /* clientIp */
        cReqLoginDTO.setUserAgent( sUserAgent ); /* user-agent */

        return loginService.loginProcess( response, cReqLoginDTO );
    }

    /**
     * 로그인된 사용자의 로그아웃 프로세스를 처리합니다. 사용자의 세션을 무효화하고 인증 쿠키를 제거합니다.
     *
     * @param request  클라이언트 요청 데이터를 포함하는 HttpServletRequest 객체
     * @param response 클라이언트에 응답을 전달하기 위한 HttpServletResponse 객체
     * @return 로그아웃 작업의 성공 또는 실패를 나타내는 결과 코드와 메시지가 포함된 ResponseEntity 객체를 반환
     * @throws Exception 로그아웃 프로세스 중 오류가 발생한 경우
     */
    @Operation(summary = "로그아웃", description = "로그아웃")
    @PostMapping("/logOut")
    public ResLoginDTO logOut(HttpServletRequest request, HttpServletResponse response, @RequestBody ApiHeaderDTO pApiHeaderDTO) throws Exception {

        // 로그아웃 처리 (예: 세션 무효화, 쿠키 삭제 등)
        ResponseCookie deleteCookie = ResponseCookie.from(SecurityConst.REFRESH_TOKEN_HEADER, "")
                .maxAge(0) // 만료 시간 0으로 설정
                .secure(true)
                .httpOnly(true)
                .sameSite("None")
                .path("/")
                .domain("localhost")
                .build();
        response.setHeader("Set-Cookie", deleteCookie.toString());

        return ResLoginDTO.builder().build();
    }

}