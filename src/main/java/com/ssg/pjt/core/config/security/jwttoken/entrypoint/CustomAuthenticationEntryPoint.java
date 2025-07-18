package com.ssg.pjt.core.config.security.jwttoken.entrypoint;

import com.ssg.pjt.core.utils.StringUtils;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

/**
 *
 */
@Slf4j
@Component
public class CustomAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final HandlerExceptionResolver resolver;

    public CustomAuthenticationEntryPoint(@Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) {
        this.resolver = resolver;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        String exception = StringUtils.toStr( request.getAttribute("exception") );
        log.info("### CustomAuthenticationEntryPoint : {}", exception);
        log.info("### CustomAuthenticationEntryPoint authException : {}", StringUtils.toStr( authException ) );

        if( request.getAttribute("exception") == null ) {
            request.setAttribute("exception", new UnsupportedJwtException(exception));
        }

        // JwtAuthenticationFilter에서 request에 담아서 보내준 예외를 처리
        resolver.resolveException(request, response, null, (Exception) request.getAttribute("exception"));

        //        String exception = StringUtils.nullToBlank( request.getAttribute("exception") );
//        log.info("### CustomAuthenticationEntryPoint : {}", exception);
//        switch ( exception )
//        {
//            case ResultCode.E9001:
//                setResponse(response, ResultCode.E9001, ResultCode.E9001_MSG);
//                break;
//            case ResultCode.E9002:
//                setResponse(response, ResultCode.E9002, ResultCode.E9002_MSG);
//                break;
//            case ResultCode.E9003:
//                setResponse(response, ResultCode.E9003, ResultCode.E9003_MSG);
//                break;
//            case ResultCode.E9005:
//                setResponse(response, ResultCode.E9005, ResultCode.E9005_MSG);
//                break;
//            default:
//                setResponse(response, ResultCode.E9004, ResultCode.E9004_MSG);
//        }
    }

    //한글 출력을 위해 getWriter() 사용
//    private void setResponse(HttpServletResponse response, String code, String message) throws IOException {
//        response.setContentType("application/json;charset=UTF-8");
//        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//
//        JSONObject responseJson = new JSONObject();
//        responseJson.put("httpStatus", HttpServletResponse.SC_UNAUTHORIZED);
//        responseJson.put("resultMsg", message);
//        responseJson.put("resultCode", code);
//        responseJson.put("data", null);
//
//        response.getWriter().print(responseJson);
//    }

}
