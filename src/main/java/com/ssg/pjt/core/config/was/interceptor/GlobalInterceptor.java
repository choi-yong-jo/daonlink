package com.ssg.pjt.core.config.was.interceptor;

import com.ssg.pjt.biz.dto.AdminMstDTO;
import com.ssg.pjt.core.utils.CookieUtils;
import com.ssg.pjt.core.utils.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/**
 * GlobalInterceptor is an implementation of the {@code HandlerInterceptor} interface.
 * It provides three main methods for handling HTTP requests and responses at different stages of a request's lifecycle.
 *
 * This class is primarily used to perform tasks such as pre-processing requests before they reach the controller,
 * post-processing after the controller's method execution, and cleanup or logging after rendering the view.
 */
@Slf4j
public class GlobalInterceptor implements HandlerInterceptor{

    /**
     * 전처리 핸들러로, 요청이 컨트롤러에 도달하기 전에 실행됩니다.
     * 요청 URI를 기반으로 특정 요청을 처리하거나 무시할 수 있습니다.
     *
     * @param request 클라이언트의 HTTP 요청을 나타내는 객체
     * @param response 서버에서 클라이언트로 반환되는 HTTP 응답 객체
     * @param handler 실행될 핸들러(컨트롤러 메서드 또는 다른 처리 로직)
     * @return 요청 처리를 계속 진행할지 여부를 나타내는 boolean 값. {@code false}를 반환하면 요청 처리가 중단됩니다.
     * @throws Exception 핸들링 과정에서 발생할 수 있는 예외
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String sUri = request.getRequestURI();

        log.info("GlobalInterceptor preHandle");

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

    /**
     * 핸들러 메서드가 호출된 후 실행되며, {@code ModelAndView}에 속성을 추가하는 등 추가적인 처리를 허용합니다.
     * 이 메서드는 쿠키에서 가져온 로그인된 관리자 정보를 사용하여 "adminInfo" 속성을 채우려고 시도합니다.
     *
     * @param request 필수 데이터(예: 쿠키)를 가져올 수 있는 HTTP 요청 객체
     * @param response 일반적으로 이 메서드에서는 사용되지 않지만 잠재적으로 필요할 경우 사용할 수 있는 HTTP Response 객체
     * @param handler 요청을 처리하기 위해 선택된 핸들러(또는 컨트롤러 메서드)
     * @param modelAndView 추가 속성을 추가할 수 있는 {@code ModelAndView} 객체 (null이 아닌 경우);
     *                     null인 경우 처리는 건너뜁니다.
     * @throws Exception 후처리 중 오류가 발생할 경우 예외를 던집니다.
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("GlobalInterceptor postHandle");

        if (modelAndView != null) {
            modelAndView.addObject("menuUuid", StringUtils.nullToBlank(request.getParameter("menuUuid")));

            // AdminMstDTO 객체를 쿠키에서 가져옴
            AdminMstDTO adminInfo = CookieUtils.getLoginUserInfo(request);
            modelAndView.addObject("adminInfo", adminInfo);
        } else {
            log.info("ModelAndView is null. Skipping adminInfo population.");
        }
    }

    /**
     * 요청이 완전히 처리된 후 실행되며, 리소스 정리 또는 추가 로깅을 수행할 수 있습니다.
     * 이 메서드는 뷰가 렌더링된 이후에 호출됩니다.
     *
     * @param request 트랜잭션의 일부로 사용된 HTTP 요청 객체
     * @param response 트랜잭션 중 사용된 HTTP 응답 객체
     * @param handler 실행된 핸들러(또는 컨트롤러 메서드)
     * @param ex 요청 처리 중 발생한 예외, 예외가 없었을 경우 null
     * @throws Exception 후처리 완료 중 오류가 발생할 경우 예외를 던집니다.
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }

}
