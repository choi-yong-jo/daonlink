package com.ssg.pjt.core.config.message.config;


import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.util.Locale;

/**
 * MessageSourcesConfig.java
 * [공통] 다국어 언어 메시지 설정 관련
 *
 *
 * @author 김윤섭
 * @since 2025-07-14
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-14	김윤섭		    최초 작성
 *   2025-07-21   김윤섭         DB -> properties 설정 변경
 * </pre>
 */
@Slf4j
@Configuration
public class MessageSourcesConfig {

    @Bean
    public MessageSource messageSource() {

        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:message/message-common");
//        messageSource.setBasenames(
//                "classpath:message/message-common"
//                , "classpath:message/message-common_en"
//                , "classpath:message/message-common_ko"
//        );

        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setCacheSeconds(5);
        // locale에 해당하는 file이 없을 경우 system locale을 사용
        messageSource.setFallbackToSystemLocale(false);
        log.info(" ### MessageSourcesService ### messageSource : "+messageSource);
        log.info("message : {}", messageSource.getMessage("E9001", null, Locale.getDefault()));


        return messageSource;
    }




}
