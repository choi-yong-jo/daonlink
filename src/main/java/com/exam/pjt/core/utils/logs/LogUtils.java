package com.exam.pjt.core.utils.logs;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.exam.pjt.core.utils.StringUtils;
import com.fasterxml.jackson.databind.ObjectMapper;

import lombok.extern.slf4j.Slf4j;

/**
 *
 */
@Slf4j
public final class LogUtils {

    /**
     * Operation Title 생성
     * @param pOperation
     * @return
     * @throws Exception
     */
    public static final String getOperation( Class<?> cls, String pOperation )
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
    public static final String getOperation( String pOperation )
    {
        String sOperation = "### [" + pOperation + "] ### ";
        return sOperation;
    }

    /**
     * JSON String log
     * @param jsonStr
     * @return
     */
    public static final String getJsonLog( String jsonStr )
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
}

