package com.daon.pjt.core.utils.logs;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.daon.pjt.core.utils.StringUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

/**
 *
 */
@Slf4j
public class LogUtils {

    /**
     * Operation Title 생성
     * @param pOperation
     * @return
     * @throws Exception
     */
    public static String getOperation( Class<?> cls, String pOperation )
    {
        String sOperation = cls.getSimpleName() + "."+ pOperation;
        return getOperation( sOperation );
    }
    /**
     * Operation Title 생성
     * @param pOperation
     * @return
     * @throws Exception
     */
    public static String getOperation( String pOperation )
    {
        return "### [" + pOperation + "] ### ";
    }


    /**
     * JSON String log
     * @param jsonStr
     * @return
     */
    public static String getJsonLog( String jsonStr )
    {
        String sOperation = getOperation( LogUtils.class, "getJsonLog");

        String sLogJson = "";
        JSONObject json = null;

        try {

            if( StringUtils.isNull( jsonStr ) )
                return "";

            json = ( JSONObject ) new JSONParser().parse( jsonStr );

            if( json == null )
                return "";

            if( !json.isEmpty() )
            {
                ObjectMapper cObjectMapper = new ObjectMapper();
                sLogJson = cObjectMapper.writerWithDefaultPrettyPrinter().writeValueAsString( cObjectMapper.readValue( jsonStr , Object.class) );
            }

        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
        }

        return sLogJson;
    }

    /**
     * log.info log 공통
     * @param pOperation
     * @param pTitle
     * @param pObj
     */
    public static void info( String pOperation, String pTitle , Object pObj )
    {
        String sTitle = "";
        if( StringUtils.isNotNull( pTitle ) ){
            sTitle =  pTitle;
        }
        log.info( "####################################################################");
        log.info( pOperation + sTitle +" ==> {}" , pObj);
        log.info( "####################################################################");
    }

    /**
     * log.info log 공통
     * @param pOperation
     * @param pTitle
     * @param pObj
     */
    public static void error( String pOperation, String pTitle , Object pObj )
    {
        String sTitle = "";
        if( StringUtils.isNotNull( pTitle ) ){
            sTitle =  pTitle;
        }
        log.error( "$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
        log.error( pOperation + sTitle +" ==> {}" , pObj);
        log.error( "$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$");
    }
}

