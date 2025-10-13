package com.daon.pjt.core.config.message.utils;

import com.daon.pjt.core.utils.BeanUtils;
import org.springframework.context.MessageSource;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.Map;

public class LocaleMessageUtils {

    public static String makeLocaleMessage( String code, String sKor, String sEng, String locale ) {
        String sMsg = "";
        /**
         * Locale 한국어
         */
        if( locale.equals( Locale.KOREAN.getLanguage() ) )
        {
            sMsg = sKor;
        }
        /**
         * Locale 영어
         */
        else if( locale.equals( Locale.ENGLISH.getLanguage() ) )
        {
            sMsg = sEng;
        }
        return sMsg;
    }

    public static String getLocaleMessage( String code, Object[] args, Locale locale ) {
        if( locale == null )
            locale = Locale.getDefault();

        /**
         * DB MessageSource Bean 정보 가져옴
         */
        MessageSource cMessageSource = ( MessageSource ) BeanUtils.getBean("messageSourceDB");
//        MessageSource cMessageSource = null;
        return cMessageSource.getMessage(code, args, locale);
    }

    /**
     * localeMessageMap MessageFormat 가져오기
     * @param map : localeMessageMap KOR / ENG
     * @param code : message code
     * @param locale : 국가 ko / en
     * @return MessageFormat
     */
    public static MessageFormat getLocaleMessageMap(Map<String, MessageFormat> map, String code, Locale locale ) {
        MessageFormat messageFormat = null;
        if( locale.equals( Locale.KOREA) )
        {
            messageFormat = map.get( code );
        }
        else if( locale.equals( Locale.ENGLISH) )
        {
            messageFormat = map.get( code );
        }
        return messageFormat;
    }
}
