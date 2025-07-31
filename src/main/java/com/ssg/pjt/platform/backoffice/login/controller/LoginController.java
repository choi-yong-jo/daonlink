package com.ssg.pjt.platform.backoffice.login.controller;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.biz.dto.BoardDTO;

import com.ssg.pjt.platform.backoffice.api.login.dto.ResLoginDTO;
import com.ssg.pjt.platform.backoffice.login.service.LoginService;
import com.ssg.pjt.platform.backoffice.web.bbsManage.service.NoticeManageService;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.StringUtils;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@RestController(value = "BackOffice")
public class LoginController{
    
    private final LoginService loginService;

    private final NoticeManageService noticeManageService;

    /**
     * "/index" 엔드포인트 요청을 처리하고 로그인 페이지를 렌더링합니다.
     * 로그인 페이지에 공지사항 목록을 전달하여 표시하도록 처리합니다.
     *
     * @return "login"이라는 뷰 이름과 공지사항 목록을 포함하는 {@code ModelAndView} 객체를 반환합니다.
     * @throws Exception 공지사항 목록을 가져오는 중 에러가 발생한 경우 발생합니다.
     */
//    @RequestMapping( value = "/index" )
//    public ModelAndView index() throws Exception {
//        ModelAndView mav = new ModelAndView("login");
//
//        // 공지사항 목록 조회
//        Map<String, Object> boardParams = new HashMap<>();
//        boardParams.put("srchDelYn",        "N");
//        boardParams.put("srchBoardCtgryCd", "00");
//        boardParams.put("srchLoginViewYn",  "Y");
//        boardParams.put("offset",           0);
//        boardParams.put("limit",            5);
////        List<BoardDTO> noticeList   = noticeManageService.selectBoardList(boardParams);
//        mav.addObject("noticeList", new ArrayList<>());
//
//        return mav;
//    }

    /**
     * 사용자의 자격 증명을 인증하고 액세스 토큰을 생성하여 로그인 프로세스를 처리합니다.
     *
     * @param params   사용자 ID와 비밀번호와 같은 로그인 매개변수를 포함한 맵
     * @param request  HTTP 서블릿 요청 객체
     * @param response HTTP 서블릿 응답 객체
     * @return 인증에 성공하면 액세스 토큰이 포함된 ResLoginDTO 객체를 담은 ResponseEntity를 반환
     * @throws Exception 로그인 프로세스 중 오류가 발생한 경우
     */
    @Operation(summary = "로그인", description = "로그인")
    @RequestMapping("/api/bo/loginProc")
    @ResponseBody
    public ResponseEntity<ResLoginDTO> signInProcess(@RequestBody Map<String, Object> params, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Map<String, Object> result = loginService.loginProcess(request, response, params);
        String accessToken = StringUtils.nullToBlank(result.get("accessToken"));

        ResLoginDTO res = new ResLoginDTO();
        res.setAccessToken(accessToken);

        return ResponseEntity.ok(res);
    }

    /**
     * 로그인된 사용자의 로그아웃 프로세스를 처리합니다. 사용자의 세션을 무효화하고 인증 쿠키를 제거합니다.
     *
     * @param request  클라이언트 요청 데이터를 포함하는 HttpServletRequest 객체
     * @param response 클라이언트에 응답을 전달하기 위한 HttpServletResponse 객체
     * @return 로그아웃 작업의 성공 또는 실패를 나타내는 결과 코드와 메시지가 포함된 ResponseEntity 객체를 반환
     * @throws Exception 로그아웃 프로세스 중 오류가 발생한 경우
     */
    @RequestMapping("/api/bo/logOut")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> logOut(HttpServletRequest request, HttpServletResponse response) throws Exception {
        // 로그인 사용자 정보 확인
        AdminMstDTO loginUser = CookieUtils.getLoginUserInfo(request);

        // 결과 데이터를 저장할 Map 생성
        Map<String, Object> responseMap = new HashMap<>();

        if (loginUser == null) {
            // 만약 로그인된 사용자가 없는 경우
            log.warn("로그아웃 실패: 로그인된 사용자 정보 없음");
            responseMap.put("resultCode",      ResultCode.E9001);
            responseMap.put("resultMessage",   ResultCode.E9001_MSG);
            return ResponseEntity.ok(responseMap);
        }

        // 로그아웃 처리 (예: 세션 무효화, 쿠키 삭제 등)
        ResponseCookie deleteCookie = ResponseCookie.from("RefToken", "")
                .maxAge(0) // 만료 시간 0으로 설정
                .secure(true)
                .httpOnly(true)
                .sameSite("None")
                .path("/")
                .domain("localhost")
                .build();
        response.setHeader("Set-Cookie", deleteCookie.toString());

        // 성공 시 응답에 결과 추가
        responseMap.put("resultCode",      ResultCode.OK);
        responseMap.put("resultMessage",   "로그아웃 성공");

        return ResponseEntity.ok(responseMap);
    }

}