package com.daon.pjt.core.config.multipart;

import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.util.unit.DataSize;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.MultipartFilter;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

import jakarta.servlet.MultipartConfigElement;
import lombok.extern.slf4j.Slf4j;

/**
 * MultipartResolver 설정
 * @history
 * 2024.10.17 | kys | 최초작성
 */
@Slf4j
public class MultipartConfig {

    /**
    * MultipartResolver 설정
    * @history
    * 2024.10.23 | kys | 최초작성
    */
    @Bean(name = "multipartResolver")
    public MultipartResolver multipartResolver()
    {
        return new StandardServletMultipartResolver();
    }

    /**
     * MultipartResolver 설정
     * @history
     * 2024.10.23 | kys | 최초작성
     */
    public MultipartConfigElement multipartConfigElement() {
        MultipartConfigFactory factory = new MultipartConfigFactory();
        // 파일이 저장될 디렉토리 위치를 설정합니다.
        // factory.setLocation("/upload");
        // multipart/form-data 요청에 허용되는 최대값을 설정합니다.
        factory.setMaxRequestSize(DataSize.ofMegabytes(10));
        // 업로드된 파일에 허용되는 최대 크기를 설정합니다.
        factory.setMaxFileSize(DataSize.ofMegabytes(10));

        return factory.createMultipartConfig();
    }


    /**
     * MultipartFilter 재정의
     * @history
     * 2024.10.23 | kys | 최초작성
     */
    @Bean
    @Order(0)
    public MultipartFilter multipartFilter() {
           MultipartFilter multipartFilter = new MultipartFilter();
           multipartFilter.setMultipartResolverBeanName("multipartResolver");
           return multipartFilter;
    }

}
