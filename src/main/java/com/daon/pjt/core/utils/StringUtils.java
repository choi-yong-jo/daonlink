package com.daon.pjt.core.utils;

import com.daon.pjt.core.utils.logs.LogUtils;
import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;

/**
 * 문자열 관련 Utils
 */
@Slf4j
public final class StringUtils {

    /**
     * String 문자열 null 인경우 "" return
     * @param obj
     * @return
     */
    public static String nullToBlank( Object obj )
    {
        return "null".equals( String.valueOf( obj ) ) ? "" : String.valueOf( obj );
    }

    /**
     * 문자 조합
     * parameter 2개 문자열 1자리씩 문자 조합
     * @param pFirstData
     * @param pSecondData
     * @return 문자 조합
     */
    public static String combine( String pFirstData, String pSecondData )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class, "combine" );

        String sFirstData = toStr(pFirstData);
        String sSecondData = toStr(pSecondData);

        if( "".equals( sFirstData ) )
            throw new RuntimeException(sOperation + "first string is null");

        if( "".equals( sSecondData ) )
            throw new RuntimeException(sOperation + "second string is null");

        String sCombine = "";

        if ( sFirstData.length() == sSecondData.length() )
        {
            for (int i = 0; i < sFirstData.length(); i++)
            {
                sCombine += sFirstData.charAt(i);
                sCombine += sSecondData.charAt(i);
            }
        } else {
            sCombine = sFirstData + sSecondData;
        }
        return sCombine;
    }
    /**
     * CamelCase 처리
     * @param pStr
     * @return
     */
    public static String camelToString( String pStr )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class, "camelToString" );

        String sStr = toStr( pStr );
        if( "".equals( sStr ) )
            throw new RuntimeException(sOperation + "camel target string is null");

        sStr = sStr.toLowerCase();
        StringBuilder sb = new StringBuilder();
        for( int i=0; i< sStr.length(); i++ )
        {
            char c = sStr.charAt( i );
            String s = toStr( c );
            if( s.equals( "_" ) )
            {
                s = toStr( sStr.charAt( i + 1 ) ).toUpperCase();
                sb.append( s );
                i++;
            }
            else
            {
                sb.append( s );
            }
        }

        return sb.toString();
    }

    /**
     * 암호화 key 생성
     * @return
     */
    public static String getOtpFix(String sFix1, String sFix2)
    {
        return StringUtils.combine( sFix1, sFix2 );
    }

    /**
     * null 여부 확인
     * @return
     */
    @SuppressWarnings("rawtypes")
    public static boolean isNull( Object obj )
    {
        if( obj == null ) return true;
        else if( obj  instanceof String )
        {
            String sStr = toStr( obj );
            if( "".equals( sStr ) ) return true;
        }
        else if( obj  instanceof java.util.Map )
        {
            return ((java.util.Map) obj).isEmpty();
        }
        else if( obj  instanceof java.util.List )
        {
            return ((java.util.List) obj).isEmpty();
        }

        return false;
    }
    /**
     * not null 여부 확인
     * @return
     */
    public static boolean isNotNull( Object obj )
    {
        return isNull( obj ) == true ? false : true;
    }

    /**
     * oracle encoding
     * KSC5601 > US7ASCII  encode 변환
     * @param pStr
     * @return
     */
    public static String encodeUS7ASCII( String pStr )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class, "encodeUS7ASCII" );

        String sStr = toStr( pStr );
        if( "".equals( sStr ) ) return "";

        String rsStr = "";
        try {
            rsStr = new String( sStr.getBytes("KSC5601"),"8859_1" );
        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new RuntimeException( sOperation + e.getMessage() );
        }
        return rsStr;
    }

    /**
     * oracle encoding
     * US7ASCII > KSC5601  encode 변환
     * @param pStr
     * @return
     */
    public static String decodeUS7ASCII(  String pStr  )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class, "decodeUS7ASCII" );

        String sStr = toStr( pStr );
        if( "".equals( sStr ) ) return "";

        String rsStr = "";
        try {
            rsStr = new String( sStr.getBytes("8859_1"),"KSC5601" );
        } catch (Exception e) {
            log.error( sOperation + e.getMessage() );
            throw new RuntimeException( sOperation + e.getMessage() );
        }

        return rsStr;
    }

    /**
     * LPAD 특정 길이 문자 채움
     * @param pStr
     * @param iLength
     * @return default space
     */
    public static String lPad( String pStr, int iLength ) throws Exception
    {
        return lPad(pStr, iLength, ' ');
    }

    /**
     * LPAD 특정 길이 문자 채움
     * @param pStr
     * @param iLength
     * @param pS
     * @return default space
     */
    public static String lPad( String pStr, int iLength, char pS )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class,"lPad");
        String sStr = toStr( pStr );

        if( "".equals( sStr ) )
            throw new RuntimeException(sOperation + "LPad Target String is null");

        if( iLength <= 0 )
            throw new RuntimeException(sOperation + "LPad Length Size is not over zero[0]");

        String sFormat = "%"+iLength+"s";
        String sFormatStr = String.format( sFormat, sStr );

        StringBuilder sb = new StringBuilder();

        for( char c : sFormatStr.toCharArray() )
        {
            String s = toStr( c );
            String sPattern = toStr( pS );
            if( !"".equals( sPattern ) )
            {
                if( " ".equals( s ))
                {
                    s = s.replace( s, sPattern );
                }
            }
            sb.append( s );
        }

        return sb.toString();
    }

    /**
     * RPAD 특정 길이 문자 채움
     * @param pStr
     * @param iLength
     * @return default space
     */
    public static String rPad( String pStr, int iLength) throws Exception
    {
        return rPad(pStr, iLength, ' ');
    }
    /**
     * RPAD 특정 길이 문자 채움
     * @param pStr
     * @param iLength
     * @param pS
     * @return default space
     */
    public static String rPad( String pStr, int iLength, char pS )
    {
        String sOperation = LogUtils.getOperation(StringUtils.class,"rPad");

        String sStr = toStr( pStr );

        if( "".equals( sStr ) )
            throw new RuntimeException(sOperation + "RPad Target String is null");

        if( iLength == 0 )
            throw new RuntimeException(sOperation + "RPad Length Size is 0");

        String sFormat = "%-"+iLength+"s";
        String sFormatStr = String.format( sFormat, sStr );

        StringBuilder sb = new StringBuilder();

        for( char c : sFormatStr.toCharArray() )
        {
            String s = toStr( c );
            String sPattern = toStr( pS );
            if( !"".equals( sPattern ) )
            {
                if( " ".equals( s ))
                {
                    s = s.replace( s, sPattern );
                }
            }
            sb.append( s );
        }

        return sb.toString();
    }

    /**
     *
     * @param sUserId
     * @return
     */
    public static boolean isBlank(String sUserId) {
        return false;
    }

    /**
     * 특정 바이트로 문자 자르기
     * @param input
     * @param maxBytes
     * @return
     */
    public static String trimToByteLength(String input, int maxBytes) {
        if (input == null) {
            return null;
        }

        byte[] bytes = input.getBytes(StandardCharsets.UTF_8);
        if (bytes.length <= maxBytes) {
            return input; // 이미 4000 바이트 이하라면 자를 필요 없음
        }

        int length = 0;
        for (int i = 0; i < input.length(); i++) {
            length += input.substring(i, i + 1).getBytes(StandardCharsets.UTF_8).length;
            if (length > maxBytes) {
                return input.substring(0, i); // 최대 바이트 길이에 도달하면 자르기
            }
        }
        return input;
    }


    /**
     * Object => String 변환
     * @param pObj
     * @return
     */
    public static String toStr( Object pObj )
    {
        return nullToBlank( pObj );
    }

}
