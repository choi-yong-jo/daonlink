package com.exam.pjt.core.config.was.interceptor;

import jakarta.servlet.http.Cookie;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/**
 * Interceptor 설정
 * @description
 * @history
 * 2024.10.17 | kys | 최초작성
 */
@Slf4j
public class GlobalInterceptor implements HandlerInterceptor{

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String sUri = request.getRequestURI();

        /**
         * URL / 호출 되었을 경우
         * 진행 안함
         */
//        if( "/".equals(sUri) ){
//
//            String sCookieValue = "";
//            Cookie[] cookies = request.getCookies();
//            for (Cookie cookie : cookies) {
//                if( cookie.getName().equals("Refresh-Token") )
//                {
//                    sCookieValue = cookie.getValue();
//                }
//            }
//
//            log.info("postHandle Refresh-Token : {}", sCookieValue);
//
//            // return false;
//        }

        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,ModelAndView modelAndView) throws Exception {
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
    }


}
