package com.exam.pjt.core.config.was.filter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartHttpServletRequest;

import com.exam.pjt.core.config.was.filter.wrapper.RequestWrapper;
import com.exam.pjt.core.config.was.filter.wrapper.ResponseWrapper;
import com.exam.pjt.core.utils.ConvertUtils;
import com.exam.pjt.core.utils.StringUtils;
import com.exam.pjt.core.utils.logs.LogUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class GlobalFilter implements Filter{

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        String sOperation = LogUtils.getOperation(GlobalFilter.class,"doFilter");

        // JSON DATA 변환 가능 여부 확인
        if( this.isConvertJsonData( request ) )
        {
            // application/json, form-data filter
            this.servletFilter(request, response, chain);
        }
        else
        {
            chain.doFilter( request, response);
        }


    }

    /**
     * 20241025 ServletRequest에서 JSON DATA 변환 가능한 Content-Type 확인
     * Content-Type
     * application/json
     * application/x-www-form-urlencoded
     * @param cRequest
     * @return true/false
     */
    @SuppressWarnings("unlikely-arg-type")
    public boolean isConvertJsonData( ServletRequest cRequest )
    {
        // Request Content-Type
        String sContentType = ConvertUtils.toStr( cRequest.getContentType() );

        if( sContentType.startsWith( MediaType.APPLICATION_JSON_VALUE  )
                || sContentType.startsWith( MediaType.APPLICATION_FORM_URLENCODED_VALUE ) )
        {
            return true;
        }
        else
        {
            return false;
        }

    }
    /**
     * 20241031 ServletRequest에서 MultipartFile 변환 가능한 Content-Type 확인
     * Content-Type
     * multipart/form-data
     * @param cRequest
     * @return true/false
     */
    @SuppressWarnings("unlikely-arg-type")
    public boolean isMultipartFile( ServletRequest cRequest )
    {
        // Request Content-Type
        String sContentType = ConvertUtils.toStr( cRequest.getContentType() );

        if( sContentType.startsWith( MediaType.MULTIPART_FORM_DATA_VALUE  ) )
        {
            return true;
        }
        else
        {
            return false;
        }

    }

    /**
     * 20241025 application/json, form-data JSON LOG 확인 및 Filter 처리
     * @param request
     * @param response
     * @param chain
     * @throws IOException
     * @throws ServletException
     */
    public void servletFilter( ServletRequest request, ServletResponse response, FilterChain chain ) throws IOException, ServletException
    {
        final RequestWrapper cRequestWrapper = new RequestWrapper( (HttpServletRequest) request );

        final ResponseWrapper cResponseWrapper = new ResponseWrapper( (HttpServletResponse) response );

        chain.doFilter( cRequestWrapper, cResponseWrapper);

        String sResponseBody = cResponseWrapper.getDataStreamToString();
        log.info("response parameters sResponseBody : \n" + sResponseBody );
        /**
         * Response body 값 JSON 변경
         */
        String sLogJson = "";
        if( StringUtils.isNotNull( sResponseBody ) )
        {
            ObjectMapper cObjectMapper = new ObjectMapper();
            sLogJson = cObjectMapper.writerWithDefaultPrettyPrinter().writeValueAsString( cObjectMapper.readValue( sResponseBody , Object.class) );
        }

        /**
         * 응답 결과값이 있을 경우에만 진행된다.
         */
        if( StringUtils.isNotNull( sLogJson ) )
        {
            log.info("response parameters : \n" + sLogJson );

            byte[] responseMessageBytes = sResponseBody.getBytes( StandardCharsets.UTF_8 );
            int contentLength = responseMessageBytes.length;

            response.setContentLength(contentLength);
            response.getOutputStream().write(responseMessageBytes);
            response.flushBuffer();
        }

    }

}
