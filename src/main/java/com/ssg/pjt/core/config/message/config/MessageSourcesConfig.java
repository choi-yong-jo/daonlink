package com.ssg.pjt.core.config.message.config;


import com.ssg.pjt.core.config.message.support.CustomReloadableResourceBundleMessageSource;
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

        CustomReloadableResourceBundleMessageSource messageSource = new CustomReloadableResourceBundleMessageSource();
        /**
         * classpath 자원의 경우는 reload기능이 적용디지 않는다
         * reload대상 메시지는 classpath가 아닌 파일 자원을 이용해야 한다.
         * file:~~~~~
         */
        messageSource.setBasenames(
                "file:src/main/resources/message/message-common"
        );

        messageSource.setDefaultEncoding("UTF-8");
        /**
         * CacheSeconds
         * -1 : reload 하지않음
         * 설정된 시간마다 message properties 파일을 reload 한다
         */
        messageSource.setCacheSeconds(600);
        /**
         * locale에 해당하는 file이 없을 경우 system locale을 사용
         */
        messageSource.setFallbackToSystemLocale(false);

        return messageSource;
    }




}
