package com.exam.pjt.core.utils;

import java.io.PrintWriter;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;

import com.exam.pjt.core.utils.logs.LogUtils;

import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

/**
 *
 *
 */
@Slf4j
public final class ResponseUtils {

    /**
    *
    * @param pObj
    */
    public static void responseJson( HttpServletResponse response, Object pData )
    {
        String sOperation = LogUtils.getOperation(ResponseUtils.class,"responseJson");
        response.setContentType( MediaType.APPLICATION_JSON_VALUE );
        response.setCharacterEncoding( "UTF-8" );
        response.setStatus( HttpStatus.OK.value() );
        responseWrite(response, pData);
    }
    /**
     *
     * @param pObj
     */
    public static void responseStr( HttpServletResponse response, Object pData )
    {
        String sOperation = LogUtils.getOperation(ResponseUtils.class,"responseStr");
        response.setContentType( MediaType.TEXT_PLAIN_VALUE );
        response.setCharacterEncoding( "UTF-8" );
        response.setStatus( HttpStatus.OK.value() );
        responseWrite(response, pData);
    }

    /**
    *
    * @param pObj
    */
    public static void responseWrite( HttpServletResponse response, Object pData )
    {
        String sOperation = LogUtils.getOperation(ResponseUtils.class,"write");

        PrintWriter cPrintWriter = null;
        try {
            log.info( sOperation +  pData);
            cPrintWriter = response.getWriter();
            cPrintWriter.print( pData );
        } catch (Exception e) {
            log.error(sOperation + e.getMessage());
        } finally {
            if( cPrintWriter != null )
            {
                cPrintWriter.flush();
                cPrintWriter.close();
            }
        }
    }

}
