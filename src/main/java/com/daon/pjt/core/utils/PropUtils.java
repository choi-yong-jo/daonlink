package com.daon.pjt.core.utils;

import java.io.Reader;
import java.util.Properties;

import com.daon.pjt.core.config.exception.BizServiceException;
import org.apache.ibatis.io.Resources;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.daon.pjt.core.utils.logs.LogUtils;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public final class PropUtils {

    private static String profile;

    @Value("${spring.profiles.active:local}")
    public void setProfiles( String value)
    {
        profile = StringUtils.toStr( value );
    }

    /**
     * 실시간 Properties Read Utils
     * @param sKey
     * @return
     */
    public static String getResourceProperty( String sKey ) throws Exception
    {
        String sOperation = LogUtils.getOperation(PropUtils.class, "getResourceProperty");

        if( StringUtils.isNull( sKey ) )
        {
            log.error( sOperation + "조회할 key 값이 없습니다." );
            return "";
        }

        Properties cProperties = new Properties();
        Reader cReader = null;
        try {

            String sPath = "";

            log.info( sOperation + " profile ["+profile+"]" );

            if( StringUtils.isNull( profile ) )
                sPath = "config/application-local.yml";
            else
                sPath = "config/application-"+profile+".yml";

            log.info( sOperation + " sPath ["+sPath+"]" );

            cReader = Resources.getResourceAsReader( sPath );
            cProperties.load( cReader );

        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new BizServiceException( sOperation + e.getMessage() );
        } finally {
            if( cReader != null )
                cReader.close();
        }

        return StringUtils.toStr( cProperties.get( sKey ) );
    }
}
