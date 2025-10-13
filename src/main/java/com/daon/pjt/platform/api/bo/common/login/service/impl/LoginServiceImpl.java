package com.daon.pjt.platform.api.bo.common.login.service.impl;

import com.daon.pjt.biz.common.admin.dto.BizAdminDTO;
import com.daon.pjt.biz.common.jwt.BizJwtToken;
import com.daon.pjt.biz.common.login.BizLogin;
import com.daon.pjt.biz.common.login.BizLoginLog;
import com.daon.pjt.core.constant.ResultCode;
import com.daon.pjt.core.config.security.constant.SecurityConst;
import com.daon.pjt.core.utils.RequestUtils;
import com.daon.pjt.core.utils.constant.ExpireTime;
import com.daon.pjt.core.utils.logs.LogUtils;
import com.daon.pjt.platform.api.bo.common.login.service.LoginService;
import com.daon.pjt.platform.api.bo.common.login.dto.req.ReqLoginDTO;
import com.daon.pjt.platform.api.bo.common.login.dto.res.ResLoginDTO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;

import java.util.Map;

@Slf4j
@Service(value = "BackofficeLoginService")
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final BizLogin cBizLogin;

    private final BizLoginLog cBizLoginLog;

    private final BizJwtToken cBizJwtToken;

    private final AuthenticationManager authenticationManager;

    /**
     * 로그인 처리
     *
     * @param response HTTP 응답 객체로, RefreshToken을 쿠키에 설정하기 위해 사용됩니다.
     * @param cReqLoginDTO     요청으로 전달된 파라미터를 담고 있는 DTO 예: 사용자 ID, 비밀번호
     * @return 액세스 토큰을 담은 결과(Map)
     */
    @Override
    public ResLoginDTO loginProcess(HttpServletRequest request, HttpServletResponse response, ReqLoginDTO cReqLoginDTO ) throws Exception {

        String sOperation = LogUtils.getOperation(this.getClass(), "loginProcess");

        String sClientIp = RequestUtils.getClientIp(request);
        String sUserAgent = RequestUtils.getUserAgent(request);

        // 접속자 IP
        cReqLoginDTO.setClientIp(sClientIp);
        // user-Agent
        cReqLoginDTO.setUserAgent(sUserAgent);

        // 로그인 사용자 유효성 및 인증/인가 체크
        BizAdminDTO rsBizAdminDTO = cBizLogin.loginUserAuthenticationCheck( cReqLoginDTO );

        // Jwt Refresh Token 생성
        String sRefreshToken = cBizJwtToken.createRefreshToken( rsBizAdminDTO );

        // Jwt Access Token 생성
        String sAccessToken = cBizJwtToken.createAccessToken( rsBizAdminDTO );

        // 브라우져 secure cookie 에 refresh token 생성
        ResponseCookie cookie = ResponseCookie.from(SecurityConst.REFRESH_TOKEN_HEADER, sRefreshToken)
                .maxAge( ExpireTime.DAY )
                .secure(true)
                .httpOnly(true)
                .sameSite("None")
                .path("/")
                .domain("localhost")
                .build();
        response.setHeader("Set-Cookie", cookie.toString());


        // 로그인 이력 관리 등록
        cBizLoginLog.saveLoginLog(
                cReqLoginDTO.getLoginId()
                , ResultCode.OK
                , ResultCode.OK_MSG
                , sClientIp
                , sUserAgent
        );

        return ResLoginDTO.builder()
                .adminLoginId( rsBizAdminDTO.getAdminLoginId() )
                .adminUuid( rsBizAdminDTO.getAdminUuid() )
                .adminNm(  rsBizAdminDTO.getAdminNm() )
                .accessToken( sAccessToken )
                .build();
    }

    /**
     * 로그인 이력 등록 기능(추출된 메서드)
     *
     * @param pMap       요청 파라미터
     * @param ipAddr     클라이언트의 IP 주소
     * @param resultCode 결과 코드
     * @param resultMsg  결과 메시지
     * @param adminUuid  관리자 UUID
     */
    private void recordLoginHistory(Map<String, Object> pMap, String ipAddr, String resultCode, String resultMsg, String adminUuid) {
        pMap.put("ipAddr", ipAddr);            // 클라이언트 IP 주소
        pMap.put("rsltCd", resultCode);       // 결과 코드
        pMap.put("rsltMsg", resultMsg);       // 결과 메시지
        pMap.put("crtrUuid", adminUuid);      // 등록자 UUID
        pMap.put("modrUuid", adminUuid);      // 수정자 UUID
//        loginMapper.insertLoginLog(pMap);     // 로그인 이력을 DB에 저장
    }
}