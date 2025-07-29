package com.ssg.pjt.platform.backoffice.api.login.service.impl;

import com.ssg.pjt.biz.jdbc.oracle.mapper.LoginMapper;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.exception.ValidationCheckException;
import com.ssg.pjt.core.utils.JwtUtils;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.platform.backoffice.api.login.service.LoginService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseCookie;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service(value = "BackofficeLoginService")
@RequiredArgsConstructor
public class LoginServiceImpl implements LoginService {

    private final LoginMapper loginMapper;

    private final AuthenticationManager authenticationManager;

    /**
     * 로그인 처리
     *
     * @param response HTTP 응답 객체로, RefreshToken을 쿠키에 설정하기 위해 사용됩니다.
     * @param pMap     요청으로 전달된 파라미터를 담고 있는 맵입니다. 예: 사용자 ID, 비밀번호
     * @return 액세스 토큰을 담은 결과(Map)
     */
    @Override
    public Map<String, Object> loginProcess(HttpServletRequest request, HttpServletResponse response, Map<String, Object> pMap) {
        // 로그인 회원정보 조회
        Map<String, Object> memberMap = loginMapper.selectAdminMOne(pMap);
        String ipAddr = request.getRemoteAddr();

        // 사용자 정보 없을 경우
        if (StringUtils.isNull(memberMap)) {
            String rsltCd = ResultCode.E9100;
            String rsltMsg = "로그인 실패: 사용자 정보가 없습니다.";

            recordLoginHistory(pMap, ipAddr, rsltCd, rsltMsg, "FAIL");
            throw new ValidationCheckException(rsltCd, rsltMsg);
        }

        String loginId = StringUtils.nullToBlank(pMap.get("sUserId"));
        String passwd = StringUtils.nullToBlank(pMap.get("sUserPw"));

        try {
            Authentication cAuthentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginId, passwd));
            SecurityContextHolder.getContext().setAuthentication(cAuthentication);

            log.info("loginProcess cAuthentication :{}", cAuthentication);
        } catch (Exception e) {
            String rsltCd = ResultCode.E9001;
            String rsltMsg = "로그인 실패: 아이디 또는 비밀번호가 올바르지 않습니다.";

            recordLoginHistory(pMap, ipAddr, rsltCd, rsltMsg, "FAIL");
            log.error("로그인 실패: {}", e.getMessage(), e);  // 전체 스택트레이스 출력
            throw new ValidationCheckException(rsltCd, rsltMsg);
        }

        String refToken = "";

        String tokenUniqId = UUID.randomUUID().toString();
        Map<String, Object> jwtRefMap = new HashMap<>();
        jwtRefMap.put("tokenId", tokenUniqId);   // 토큰KEY
        jwtRefMap.put("adminUuid", StringUtils.nullToBlank(memberMap.get("ADMIN_UUID")));      // 사용자 유일키
        jwtRefMap.put("adminLoginId", StringUtils.nullToBlank(memberMap.get("ADMIN_LOGIN_ID")));  // 아이디
        jwtRefMap.put("adminNm", StringUtils.nullToBlank(memberMap.get("ADMIN_NM")));        // 이름
        jwtRefMap.put("role", "ADMIN");       // 권한

        /** refresh token 생성 */
        refToken = JwtUtils.getRefreshToken(loginId, jwtRefMap);

        ResponseCookie cookie = ResponseCookie.from("RefToken", refToken)
                .maxAge(60 * 60 * 24 * 30)
                .secure(true)
                .httpOnly(true)
                .sameSite("None")
                .path("/")
                .domain("localhost")
                .build();
        response.setHeader("Set-Cookie", cookie.toString());

        Map<String, Object> jwtAccMap = new HashMap<>();
        jwtAccMap.put("auth", "1");
        jwtAccMap.put("role", "ADMIN");

        /** access token 생성 */
        String accessToken = JwtUtils.getAccessToken(loginId, jwtAccMap);

        Map<String, Object> rsMap = new HashMap<>();
        rsMap.put("accessToken", accessToken);

        // 로그인 성공 이력
        recordLoginHistory(pMap, ipAddr, ResultCode.OK, ResultCode.OK_MSG, StringUtils.nullToBlank(memberMap.get("ADMIN_UUID")) );

        return rsMap;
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
        loginMapper.insertLoginLog(pMap);     // 로그인 이력을 DB에 저장
    }
}