package com.daon.pjt.core.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

/**
 * Spring boot application const 값 가져오기
 * Spring boot 기동시 가져옴
 * @Value 는 @Configuration 설정시 값 가져오지 못함
 */
@RequiredArgsConstructor
@ConfigurationProperties(prefix = "const")
@Setter
@Getter
public final class ConstructorProperties {
    private final String fix1;	// AES256 암/복호화 키 생성시 사용 1
    private final String fix2;	// AES256 암/복호화 키 생성시 사용 2
    private final String jsayptPassKey;	// jsaypt 암/복호화 키
    private final String serviceName;	// swagger 서비스명
    private final String apiVersion;	// swagger 서비스 API 버전
    private final String apiDescription;	// swagger 서비스 API 설명
    private final String apiUrl;	// swagger 서비스 API URL
    private final String apiLicenseUrl;	// swagger 서비스 API License URL
}
