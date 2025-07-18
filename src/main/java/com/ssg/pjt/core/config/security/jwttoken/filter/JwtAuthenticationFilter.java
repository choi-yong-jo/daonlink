package com.ssg.pjt.core.config.security.jwttoken.filter;

import com.ssg.pjt.core.config.security.jwttoken.provider.JwtTokenProvider;
import com.ssg.pjt.core.utils.StringUtils;
import com.ssg.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Slf4j
@Order(0)
@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider cJwtTokenProvider;

    // 🔒 Swagger 요청은 필터 제외
    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException {
        String path = request.getRequestURI();

        return path.startsWith("/daon/swagger-ui")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/daon/api-docs")
                || path.startsWith("/v3/api-docs")
                || path.startsWith("/swagger-resources")
                || path.startsWith("/api/if/")
                || path.startsWith("/webjars/");
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String sOperation = LogUtils.getOperation(JwtAuthenticationFilter.class,"JwtAuthenticationFilter");

        // Get JWT token from HTTP request
        String jwtAuthToken = cJwtTokenProvider.reserveToken( (HttpServletRequest) request );

        log.info( "### jwtAuthToken : {}", jwtAuthToken );

        try {

            // Validate Token 유효성 검사
            if( StringUtils.isNotNull( jwtAuthToken ) && cJwtTokenProvider.validateToken( jwtAuthToken ) ) {
                // 토큰이 유효할 경우 토큰에서 Authentication 객체를 가지고 와서 SecurityContext 에 저장
                Authentication cAuthentication = cJwtTokenProvider.getAuthentication( jwtAuthToken );
                SecurityContextHolder.getContext().setAuthentication(cAuthentication);
            }
        } catch ( Exception e ) {
            log.error("Exception JWT Token Filter", e);
            request.setAttribute("exception", e);
        }

//        } catch (SecurityException | MalformedJwtException e) {
//            log.error("Invalid JWT Token", e);
//            request.setAttribute("exception", ResultCode.E9001);
//        } catch (ExpiredJwtException e) {
//            log.error("Expired JWT Token", e);
//            request.setAttribute("exception", ResultCode.E9002);
//        } catch (UnsupportedJwtException e) {
//            log.error("Unsupported JWT Token", e);
//            request.setAttribute("exception", ResultCode.E9003);
//        } catch (IllegalArgumentException e) {
//            log.error("JWT claims string is empty.", e);
//            request.setAttribute("exception", ResultCode.E9004);
//        } catch (AuthenticationException e) {
//            log.error("JWT claims Authentication is empty", e);
//            request.setAttribute("exception", ResultCode.E9005);
//        }

        filterChain.doFilter(request, response);

    }

}
