package com.exam.pjt.core.config.swagger;

import org.springdoc.core.customizers.OpenApiCustomizer;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

/**
 * Swagger 설정
 *
 */
@OpenAPIDefinition(
        info = @Info(
                title = "다온링크 API 문서"
                , version = "v1.0.0"
                , description = "다온링크 API Swagger 문서"
                )
        )
@Configuration
public class SwaggerConfig implements WebMvcConfigurer{

    @Bean
    public GroupedOpenApi customTestOpenAPi() {
        String[] paths = {"/api/**/test/**"};

        return GroupedOpenApi
            .builder()
            .group("테스트 관련 API")
            .pathsToMatch(paths)
            .addOpenApiCustomizer(buildSecurityOpenApi())
            .build();
    }

    /**
     * jwt token 으로 받은 토큰을 Header 에 Authorization 이라는 이름으로 prefix 로 bearer 을 붙여서 사용할 수 있도록 한다.
     * @return
     */
    public OpenApiCustomizer buildSecurityOpenApi() {
        return OpenApi -> OpenApi.addSecurityItem(new SecurityRequirement().addList("jwt token"))
                        .getComponents()
                        .addSecuritySchemes("jwt token", new SecurityScheme()
                            .name("Authorization")
                            .type(SecurityScheme.Type.HTTP)
                            .in(SecurityScheme.In.HEADER)
                            .bearerFormat("JWT")
                            .scheme("bearer"));
    }

    /**
    * Swagger 접근 URL 및 resources 경로 설정
    * swagger-ui 사용
    */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/swagger-ui/**")
        .addResourceLocations("classpath:/META-INF/resources/webjars/swagger-ui/5.17.14/");
    }

}
