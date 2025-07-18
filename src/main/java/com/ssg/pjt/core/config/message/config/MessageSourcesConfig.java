package com.ssg.pjt.core.config.message.config;


import com.ssg.pjt.core.config.message.DatabaseReloadableResourceBundleMessageSource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class MessageSourcesConfig {

    @Bean
    public MessageSource messageSource() {
        DatabaseReloadableResourceBundleMessageSource messageSource = new DatabaseReloadableResourceBundleMessageSource();
        messageSource.setBasename("classpath:defaultMessages");
        messageSource.setDefaultEncoding("UTF-8");
        messageSource.setCacheSeconds(30);
        messageSource.setFallbackToSystemLocale(false);
        return messageSource;
    }
}
