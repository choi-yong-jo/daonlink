package com.exam.pjt.core.config.swagger;

import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "다온링크 API 문서",
                version = "v1.0.0",
                description = "다온링크 API Swagger 문서"
        ),
        security = @SecurityRequirement(name = "bearerAuth") // 하나의 보안 설정만 사용
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT 인증 (Bearer 토큰 사용)",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class SwaggerConfig implements WebMvcConfigurer {

    /**
     * Swagger 그룹화 설정
     */
    @Bean
    public GroupedOpenApi daonApi() {
        return GroupedOpenApi.builder()
                .group("daon-api")
                .packagesToScan("com.exam.pjt.platform.web.api")
                .pathsToMatch("/daon/**", "/api/**")
                .build();
    }

    /**
     * Swagger UI 리소스 매핑 설정
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/swagger-ui/**")
                .addResourceLocations("classpath:/META-INF/resources/webjars/springdoc-openapi-ui/")
                .resourceChain(false);
    }
}
