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
        log.info("CustomAuthenticationEntryPoint : {}", resolver);
        this.resolver = resolver;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException, ServletException {
        String exception = StringUtils.toStr(request.getAttribute("exception"));
        log.info("### CustomAuthenticationEntryPoint : {}", exception);
        log.info("### CustomAuthenticationEntryPoint authException : {}", StringUtils.toStr(authException));

        if (request.getAttribute("exception") == null) {
            request.setAttribute("exception", new UnsupportedJwtException(exception));
        }

        // JwtAuthenticationFilter에서 request에 담아서 보내준 예외를 처리
        resolver.resolveException(request, response, null, (Exception) request.getAttribute("exception"));
    }

}
