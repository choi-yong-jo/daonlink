package com.ssg.pjt.core.config.was;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

import com.ssg.pjt.core.config.was.interceptor.GlobalInterceptor;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;

/**
 * WebMvcConfigurer 설정
 * @description
 * @history
 * 2024.10.17 | kys | 최초작성
 */
@Slf4j
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * application.yml (local, dev, prd)
     */
    @Value("${spring.profiles.active}")
    private String springProfilesActive;

    /**
    * Interceptor 설정
    * @description
    * @history
    * 2024.10.17 | kys | 최초작성
    * 2024.10.23 | Nexacro Interceptor 설정 추가
    */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 기본 공통 Interceptor
        registry.addInterceptor( new GlobalInterceptor() );
    }
    /**
     * ViewResolvers 설정
     * @description
     * @history
     * 2024.10.17 | kys | 최초작성
     */
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.jsp("/WEB-INF/view/", ".jsp");
    }

    /**
     * root URL 접속시 index 페이지로 포워딩
     * @description
     * @history
     * 2024.10.17 | kys | 최초작성
     */
     @Override
     public void addViewControllers(ViewControllerRegistry registry) {
         registry.addViewController("/")
                 .setViewName("forward:/index"); // 페이지 경로 설정
     }

    /**
     *
     * @param registry
     * 2025-02-25
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/")
                .addResourceLocations("classpath:/static/");

        registry.addResourceHandler("/swagger-ui/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/swagger-ui/")
                .resourceChain(false);

        registry.addResourceHandler("/webjars/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/")
                .resourceChain(false);

        // 현재 활성화된 profile 중에 'local'이 포함된 경우만 해당 경로 매핑
        if (springProfilesActive.equals("local")) {
            // C:/ssgTest/upload/images/ 디렉토리를 URL 경로로 매핑
            registry.addResourceHandler("/upload/images/**")
                    .addResourceLocations("file:///C:/ssgTest/upload/images/");
        }
    }

}
