package com.ssg.pjt.core.utils;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

@Slf4j
public class CookieUtils {

    /**
     * 주어진 쿠키 이름에 해당하는 값을 가져옵니다.
     *
     * @param request HttpServletRequest 객체
     * @param cookieName 가져오려는 쿠키의 이름
     * @return 쿠키 값 (없을 경우 null 반환)
     */
    public static String getCookieValue(HttpServletRequest request, String cookieName) {
        if (request.getCookies() == null) {
            return null;
        }
        Optional<Cookie> cookie = Arrays.stream(request.getCookies())
                .filter(c -> cookieName.equals(c.getName()))
                .findFirst();
        return cookie.map(Cookie::getValue).orElse(null);
    }

    /**
     * 특정 쿠키가 존재하는지 확인합니다.
     *
     * @param request HttpServletRequest 객체
     * @param cookieName 확인하려는 쿠키 이름
     * @return 쿠키 존재 여부 (true/false)
     */
    public static boolean hasCookie(HttpServletRequest request, String cookieName) {
        if (request.getCookies() == null) {
            return false;
        }
        return Arrays.stream(request.getCookies())
                .anyMatch(c -> cookieName.equals(c.getName()));
    }

    /**
     * "RefToken" 쿠키를 기반으로 로그인 사용자 정보를 가져오고, 추출된 세부 정보로
     * {@code AdminMstDTO} 객체를 구성합니다.
     *
     * @param request 클라이언트 요청 데이터를 포함하는 {@code HttpServletRequest} 객체
     * @return 사용자 정보가 채워진 {@code AdminMstDTO} 객체를 반환합니다.
     *         "RefToken" 쿠키가 없거나 오류가 발생한 경우 빈 {@code AdminMstDTO} 객체를 반환합니다.
     */
    public static AdminMstDTO getLoginUserInfo(HttpServletRequest request) {
        AdminMstDTO adminMstDTO = new AdminMstDTO();

        try {
            // 쿠키에서 Refresh Token 가져오기
            String refToken = getCookieValue(request, "RefToken");

            if (refToken != null) {
                // JWT로부터 사용자 정보 추출
                Map<String, Object> adminInfo = JwtUtils.getJwtTokenClaim(refToken);

                adminMstDTO.setAdminUuid(StringUtils.nullToBlank(adminInfo.get("adminUuid")));
                adminMstDTO.setAdminNm(StringUtils.nullToBlank(adminInfo.get("adminNm")));
                adminMstDTO.setAdminLoginId(StringUtils.nullToBlank(adminInfo.get("adminLoginId")));
                adminMstDTO.setFullEmailAddr(StringUtils.nullToBlank(adminInfo.get("fullEmailAddr")));

                // 사용자 IP 등록
                String adminIp = request.getHeader("X-Forwarded-For");
                if (adminIp == null || adminIp.isEmpty() || "unknown".equalsIgnoreCase(adminIp)) {
                    adminIp = request.getHeader("Proxy-Client-IP");
                }
                if (adminIp == null || adminIp.isEmpty() || "unknown".equalsIgnoreCase(adminIp)) {
                    adminIp = request.getHeader("WL-Proxy-Client-IP");
                }
                if (adminIp == null || adminIp.isEmpty() || "unknown".equalsIgnoreCase(adminIp)) {
                    adminIp = request.getRemoteAddr();
                }
                adminMstDTO.setUserIp(adminIp);
            } else {
                log.warn("RefToken is null. Unable to extract adminInfo.");
            }
        } catch (Exception e) {
            log.error("Error during adminInfo extraction: {}", e.getMessage(), e);
        }

		return adminMstDTO;
	}

}
