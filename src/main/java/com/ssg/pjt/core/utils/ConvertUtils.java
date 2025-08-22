package com.ssg.pjt.core.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssg.pjt.core.config.exception.BizServiceException;
import com.ssg.pjt.core.utils.logs.LogUtils;
import com.ssg.pjt.platform.backoffice.api.system.admin.dto.AdminListDTO;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.text.StringEscapeUtils;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
import java.util.stream.Stream;

/**
 *
 *
 */
@Slf4j
public class ConvertUtils {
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

        String sStr = StringUtils.toStr( pStr );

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
                String sValue = StringUtils.toStr( json.get( sKey ) );
                rsMap.put( sKey , convertToMap( sValue ) ) ;
            }
            else if( oVal instanceof List )
            {
                String sValue = StringUtils.toStr( json.get( sKey ) );
                rsMap.put( sKey , convertToList( sValue ) );
            }
            else
            {
                String sValue = StringUtils.toStr( json.get( sKey ) );
                rsMap.put( sKey , sValue );
            }
        }

        return rsMap;
    }

    /**
     * JSON String => List<Object> 변환
     * @param pStr
     * @return
     */
    @SuppressWarnings("unchecked")
    public static List<Object> convertToList( String pStr ) throws Exception
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"convertToList");
        JSONArray jsonArray =  null;

        String sStr = StringUtils.toStr( pStr );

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
                String sValue = StringUtils.toStr( oVal );
                list.add( sValue );
            }
            else if( oVal instanceof Integer )
            {
                String sValue = StringUtils.toStr( oVal );
                int iValue = toInt( sValue );
                list.add( iValue );
            }
            else if( oVal instanceof Map )
            {
                String sValue = StringUtils.toStr( oVal );
                list.add( convertToMap( sValue ) );
            }
            else if( oVal instanceof List )
            {
                String sValue = StringUtils.toStr( oVal );
                list.add( convertToList( sValue ) );
            }
        }

        return list;
    }

    /**
     * String => int 변환
     * @param pObj
     * @return
     */
    public static int toInt( Object pObj )
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"toInt");
        int rsInt = 0;
        try {
        	String sStr = StringUtils.toStr( pObj );

            if( "".equals( sStr ) || !sStr.matches("^(0|[-]?[1-9]\\d*)$") )
                throw new BizServiceException(sOperation +  "["+sStr+"]" + " is Not Number" );

            rsInt = Integer.parseInt( sStr );
		} catch (Exception e) {
			log.error( e.getLocalizedMessage() );
		}

        return rsInt;
    }

    /**
     * JSON DATA escapeHtml 처리 Utils
     * @param pJsonStr
     * @return
     */
    public static String escapeHtmlToJson( String pJsonStr )
    {
    	JSONObject rsJSONObject = new JSONObject();
    	try {

    		JSONObject json = (JSONObject) new JSONParser().parse( pJsonStr );
    		rsJSONObject = makeEscapeJSONObject( json );
		} catch (Exception e) {
			log.error("escapeHtmlToJson" + e.getLocalizedMessage());
		}
    			
        return rsJSONObject.toJSONString();
    }

    /**
     * String escape 처리 로직
     * @param pJsonStr
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static String escapeHtmlToString( String pJsonStr ) {
        return StringEscapeUtils.escapeHtml4(  pJsonStr );
    }

    /**
     * JSONArray escape 처리 로직
     * @param pJsonStr
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static JSONArray escapeHtmlToJsonArray( String pJsonStr ){
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"escapeHtmlToJsonArray");
        JSONArray rsJsonArray = new JSONArray();
        try {
        	JSONArray jsonArray = (JSONArray) new JSONParser().parse( pJsonStr );

            Iterator<Object> iterator = jsonArray.iterator();
            while(iterator.hasNext()){
                Object oVal = iterator.next();

                if( oVal instanceof String )
                {
                    rsJsonArray.add( escapeHtmlToString( StringUtils.toStr( oVal ) ) );
                }
                else if( oVal instanceof JSONObject )
                {
                    JSONObject rsJSONObejct = makeEscapeJSONObject( (JSONObject) oVal );
                    rsJsonArray.add( rsJSONObejct );
                }
            }
		} catch (Exception e) {
			log.error(e.getLocalizedMessage());
		}
        
        return rsJsonArray;
    }

    /**
     * [공통] JSON escape 처리 로직
     * @param jsonObject
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static JSONObject makeEscapeJSONObject( JSONObject jsonObject )
    {
        String sOperation = LogUtils.getOperation(ConvertUtils.class,"makeEscapeJSONObject");
        JSONObject rsObject = new JSONObject();
        
        try {
        	Iterator<String> sIter = jsonObject.keySet().iterator();
            while( sIter.hasNext() ){
                String sKey = StringUtils.toStr( sIter.next() );
                Object objJsonValue = jsonObject.get( sKey );

                if( objJsonValue  instanceof String  ) {
                    rsObject.put( sKey, escapeHtmlToString( StringUtils.toStr( objJsonValue ) ) );
                }
                else if( objJsonValue instanceof JSONObject ) {
                	JSONObject pJSONObejct = (JSONObject) objJsonValue;
                	rsObject.put( sKey, makeEscapeJSONObject( pJSONObejct ) );
                }
                else if( objJsonValue instanceof JSONArray ) {
                    rsObject.put( sKey, escapeHtmlToJsonArray( StringUtils.toStr( objJsonValue ) ) );
                }
                else {
                    rsObject.put( sKey, objJsonValue );
                }
            }
		} catch (Exception e) {
            LogUtils.error(sOperation,"", e.getLocalizedMessage());
		}

        return rsObject;
    }
    
    
    /**
     * JSON DATA unescapeHtml 처리 Utils
     * @param pJsonStr
     * @return
     */
    public static String unescapeHtmlToJson( String pJsonStr )
    {
    	JSONObject rsJSONObject = new JSONObject();
    	try {
    		JSONObject json = (JSONObject) new JSONParser().parse( pJsonStr );
    		rsJSONObject = makeUnescapeJSONObject( json );
            
		} catch (Exception e) {
			log.error(e.getLocalizedMessage());
		}
    	return rsJSONObject.toJSONString();
    }
    
    
    /**
     * [공통] JSON unescape 처리 로직
     * @param jsonObject
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static JSONObject makeUnescapeJSONObject( JSONObject jsonObject )
    {
    	JSONObject rsObject = new JSONObject();
    	try {
    		
    		Iterator<String> sIter = jsonObject.keySet().iterator();
            while( sIter.hasNext() ){
                String sKey = StringUtils.toStr( sIter.next() );
                Object objJsonValue = jsonObject.get( sKey );
                if( objJsonValue  instanceof String  ) {
                    rsObject.put( sKey, unescapeHtmlToString( StringUtils.toStr( objJsonValue ) ) );
                }
                else if( objJsonValue instanceof JSONObject ) {
                	JSONObject pJSONObejct = (JSONObject) objJsonValue;
                	rsObject.put( sKey, makeUnescapeJSONObject( pJSONObejct ) );
                }
                else if( objJsonValue instanceof JSONArray ) {
                    rsObject.put( sKey, unescapeHtmlToJsonArray( StringUtils.toStr( objJsonValue ) ) );
                }
                else {
                    rsObject.put( sKey, objJsonValue );
                }
            }
            
		} catch (Exception e) {
			log.error(e.getLocalizedMessage());
		}
        
        return rsObject;
    }
    
    /**
     * String unescape 처리 로직
     * @param pJsonStr
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static String unescapeHtmlToString( String pJsonStr ) {
        return StringEscapeUtils.unescapeHtml4(  pJsonStr );
    }
    
    /**
     * JSONArray escape 처리 로직
     * @param pJsonStr
     * @return
     * @throws Exception
     * 2025-07-17 kys 최초 작성
     */
    private static JSONArray unescapeHtmlToJsonArray( String pJsonStr ){
        JSONArray rsJsonArray = new JSONArray();
        try {
        	JSONArray jsonArray = (JSONArray) new JSONParser().parse( pJsonStr );

            Iterator<Object> iterator = jsonArray.iterator();
            while(iterator.hasNext()){
                JSONObject rsJSONObejct = makeUnescapeJSONObject( (JSONObject) iterator.next() );
                rsJsonArray.add( rsJSONObejct );
            }
		} catch (Exception e) {
			log.error( e.getLocalizedMessage() );
		}
        
        return rsJsonArray;
    }

    /**
     * DTO -> JSON String 변경
     * @param pTarget
     * @return
     */
    public static String dataObjectToJsonString(  Object pTarget ) {

        try {
            ObjectMapper cObjectMapper = new ObjectMapper();
            return cObjectMapper.writeValueAsString( pTarget );
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    /**
     * JSON String -> DTO 변경
     * @param pJsonStr
     * @param cls
     * @return
     */
    public static Object jsonConvertToDataObject( String pJsonStr, Class<?> cls ) {

        try {
            ObjectMapper cObjectMapper = new ObjectMapper();
            return cObjectMapper.readValue(pJsonStr, cls);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * DTO -> DTO 변환
     * @param pTgtDto
     * @param pCvtDto
     * @return
     */
    public static Object dataObjectToDataObject( Object pTgtDto, Class<?> pCvtDto ) {

        try {

            String sJsonStr = ConvertUtils.dataObjectToJsonString( pTgtDto );
            return ConvertUtils.jsonConvertToDataObject( sJsonStr, pCvtDto );

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




}
