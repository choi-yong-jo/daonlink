package com.ssg.pjt.core.utils;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.core.config.security.constant.SecurityConst;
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
}
