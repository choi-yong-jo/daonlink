package com.ssg.pjt.platform.backoffice.view;

import com.ssg.pjt.core.utils.logs.LogUtils;
import jakarta.faces.annotation.RequestMap;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * ErrorCtrl.java
 * Exception 발생시 /error url 호출 후 에러페이지 이동 Controller
 *
 * @author 김윤섭
 * @since 2025-08-06
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-08-06	김윤섭				최초 작성
 * </pre>
 */
@Slf4j
@Controller
public class ErrorCtrl implements ErrorController {

    /**
     * 에러페이지 이동
     * @param request
     * @return
     */
    @RequestMapping(value = "/error")
    public String handleError(HttpServletRequest request) {
        String sOperation = LogUtils.getOperation( ErrorCtrl.class, "handleError" );
        log.info( sOperation + "##### : {}", request.getRequestURI() );
        Integer errorCode = (Integer) request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);

        /* Error Code 별로 페이지 제공 */
        switch (errorCode){
            case 401:
            case 403:
            case 404:
            case 405:
                return "error/4xx";
            default:
                return "error/error";
        }
    }

}
