package com.daon.pjt.core.config.message.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.util.Locale;

/**
 * LocaleConfig.java
 * [공통] 다국어 언어 메시지 설정 관련
 * localeResolver 설정
 * default : Locale.KOREA
 *
 * @author 김윤섭
 * @since 2025-07-16
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-16	김윤섭				최초 작성
 * </pre>
 */

@Slf4j
@Configuration
public class LocaleConfig {

    /**
     * [공통] 다국어 언어 메시지 설정 관련
     * 2025-07-15
     * @return
     */
    @Bean
    public LocaleResolver localeResolver() {
        AcceptHeaderLocaleResolver localeResolver = new AcceptHeaderLocaleResolver();
        // Locale.getDefault() - os locale로 선언
        localeResolver.setDefaultLocale( Locale.KOREA );
        return localeResolver;
    }

}
