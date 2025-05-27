package com.exam.pjt.core.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import com.exam.pjt.core.exception.BizServiceException;
import com.exam.pjt.core.utils.logs.LogUtils;

import lombok.extern.slf4j.Slf4j;

/**
 *
 *
 */
@Slf4j
public final class ConvertUtils {
    /**
     * InputStream String 변환
     * @param cInputStream
     * @return
     * @throws Exception
     */
    public static String convertToString( InputStream cInputStream ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"convertToString");
        String sStr = "";
        StringBuilder sb = null;
        InputStreamReader cInputStreamReader = null;
        BufferedReader br = null;

        if( cInputStream == null )
            throw new BizServiceException( sOperation + "InputStream is null" );

        try {

            cInputStreamReader = new InputStreamReader( cInputStream , "UTF-8" );

            br = new BufferedReader( cInputStreamReader );

            sb = new StringBuilder();

            Stream<String> cStream = br.lines();
            Iterator<String> cIter = cStream.iterator();
            while( cIter.hasNext() )
            {
                sb.append( cIter.next() );
            }

            sStr = sb.toString();

        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new BizServiceException( e.getMessage() );
        } finally {
            if( br != null )
                    br.close();

            if( cInputStreamReader != null )
                    cInputStreamReader.close();
        }

        return sStr;
    }

    /**
     * @create 2024.10.17
     * @description JSON String => Map<String, Object> 변환
     * @history
     * 2024.10.17 | kys | sStr 값 null 인 경우 new Map() return
     */
    @SuppressWarnings("unchecked")
    public static Map<String, Object> convertToMap( String pStr ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"convertToMap");
        Map<String, Object> rsMap = new HashMap<String, Object>();

        String sStr = toStr( pStr );

        if(  StringUtils.isNull( sStr ) )
            return rsMap;

        JSONObject json = null;
        try {
            json = ( JSONObject ) new JSONParser().parse( sStr );
        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new BizServiceException(sOperation + "not parse JSONObject");
        }


        Set<String> cSet = json.keySet();
        Iterator<String> cIter = cSet.iterator();
        while ( cIter.hasNext() ) {
            String sKey = cIter.next();
            Object oVal = json.get( sKey );

            if( oVal instanceof Map )
            {
                String sValue = toStr( json.get( sKey ) );
                rsMap.put( sKey , convertToMap( sValue ) ) ;
            }
            else if( oVal instanceof List )
            {
                String sValue = toStr( json.get( sKey ) );
                rsMap.put( sKey , convertToList( sValue ) );
            }
            else
            {
                String sValue = toStr( json.get( sKey ) );
                rsMap.put( sKey , sValue );
            }
        }

        return rsMap;
    }

    /**
     * JSON String => List<Object> 변환
     * @param sStr
     * @return
     */
    @SuppressWarnings("unchecked")
    public static List<Object> convertToList( String pStr ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"convertToList");
        JSONArray jsonArray =  null;

        String sStr = toStr( pStr );

        if( "".equals( sStr ))
            throw new BizServiceException(sOperation + "json parse String is null");

        try {
            jsonArray = ( JSONArray ) new JSONParser().parse( sStr );
        } catch (Exception e) {
            log.error(sOperation + e.getMessage());
            throw new BizServiceException(sOperation + "not parse JSONArray");
        }

        List<Object> list = new ArrayList<Object>();
        Iterator<String> cIter = jsonArray.iterator();
        while ( cIter.hasNext() ) {
            Object oVal = cIter.next();
            if( oVal instanceof String )
            {
                String sValue = toStr( oVal );
                list.add( sValue );
            }
            else if( oVal instanceof Integer )
            {
                String sValue = toStr( oVal );
                int iValue = toInt( sValue );
                list.add( iValue );
            }
            else if( oVal instanceof Map )
            {
                String sValue = toStr( oVal );
                list.add( convertToMap( sValue ) );
            }
            else if( oVal instanceof List )
            {
                String sValue = toStr( oVal );
                list.add( convertToList( sValue ) );
            }
        }

        return list;
    }

    /**
     * String => int 변환
     * @param pStr
     * @return
     */
    public static int toInt( Object pObj ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"toInt");

        String sStr = toStr( pObj );

        int rsInt = 0;

        if( "".equals( sStr ) || !sStr.matches("^(0|[-]?[1-9]\\d*)$") )
            throw new BizServiceException(sOperation +  "["+sStr+"]" + " is Not Number" );

        rsInt = Integer.parseInt( sStr );

        return rsInt;
    }
    /**
     * Object => String 변환
     * @param pObj
     * @return
     */
    public static String toStr( Object pObj )
    {
        return StringUtils.nullToBlank( pObj );
    }


}
