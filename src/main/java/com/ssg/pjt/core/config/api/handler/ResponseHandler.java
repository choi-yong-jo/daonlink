package com.ssg.pjt.core.config.api.handler;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssg.pjt.core.config.api.constant.ResultCode;
import com.ssg.pjt.core.config.api.dto.ApiResult;
import com.ssg.pjt.core.utils.logs.LogUtils;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.MethodParameter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.http.server.ServletServerHttpResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;


@Slf4j
@RestControllerAdvice
public class ResponseHandler implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // Swagger UI 관련 경로는 제외
        String requestURI = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest().getRequestURI();

        return !requestURI.contains("/swagger-ui") &&
                !requestURI.contains("/api-docs") &&
                !requestURI.contains("/swagger-resources");

    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
            Class<? extends HttpMessageConverter<?>> selectedConverterType, ServerHttpRequest request,
            ServerHttpResponse response) {

        String sOperation = LogUtils.getOperation(ResponseHandler.class,"beforeBodyWrite");

        // Swagger UI 관련 요청은 처리하지 않고 그대로 반환
        if (request.getURI().getPath().contains("/swagger-ui") ||
                request.getURI().getPath().contains("/api-docs") ||
                request.getURI().getPath().contains("/swagger-resources")) {
            return body;
        }

        HttpServletResponse servletResponse = ((ServletServerHttpResponse) response).getServletResponse();

        int status = servletResponse.getStatus();
        HttpStatus resolve = HttpStatus.resolve(status);

        if (resolve == null) {
            return "";
        }

        log.info( sOperation + " status {}", status );
        log.info( sOperation + " resolve {}", resolve );
        log.info( sOperation + " selectedContentType {}", selectedContentType );
        log.info( sOperation + " body {}", body );
        log.info( sOperation + " is2xxSuccessful {}", resolve.is2xxSuccessful() );

        /**
         * response 가 정상인 경우 공통 response json 적용
         */
        if ( resolve.is2xxSuccessful() ) {

            /** application/json */
            if( selectedContentType.equals( MediaType.APPLICATION_JSON ) ) {
                log.info(sOperation + " " + MediaType.APPLICATION_JSON + " body [" + body + "]");
                return ApiResult.builder()
                                .httpStatus( status )
                                .resultCode( ResultCode.OK)
                                .resultMsg( ResultCode.OK_MSG )
                                .data( body )
                                .build();
            }
        }

        return body;
    }


}
