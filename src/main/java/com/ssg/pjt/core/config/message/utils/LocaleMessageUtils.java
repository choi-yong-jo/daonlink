package com.ssg.pjt.core.config.message.utils;

import com.ssg.pjt.core.utils.BeanUtils;
import org.springframework.context.MessageSource;

import java.util.Locale;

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
        return cMessageSource.getMessage(code, args, locale);
    }
}
