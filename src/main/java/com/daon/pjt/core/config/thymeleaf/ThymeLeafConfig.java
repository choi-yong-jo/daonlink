package com.daon.pjt.core.config.thymeleaf;

import lombok.RequiredArgsConstructor;
import nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect;
import nz.net.ultraq.thymeleaf.layoutdialect.decorators.strategies.GroupingStrategy;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.spring6.templateresolver.SpringResourceTemplateResolver;
import org.thymeleaf.spring6.view.ThymeleafViewResolver;
import org.thymeleaf.templatemode.TemplateMode;
import org.thymeleaf.templateresolver.ITemplateResolver;

/**
 * ThymeLeafConfig.java
 * Thymeleaf 설정 관련
 * @author 김윤섭
 * @since 2025-07-18
 * @version 1.0
 * @see
 *
 * <pre>
 * << 개정이력(Modification Information) >>
 *
 *   수정일      수정자           수정내용
 *  -------    -------------    ----------------------
 *   2025-07-18	김윤섭				최초 작성 - Sample 코드
 * </pre>
 */
@Configuration
@RequiredArgsConstructor
public class ThymeLeafConfig {

    private final ApplicationContext applicationContext;

    @Bean
    public SpringTemplateEngine templateEngine() {
        SpringTemplateEngine templateEngine = new SpringTemplateEngine();
        templateEngine.setTemplateResolver( templateResolver() );
        templateEngine.setEnableSpringELCompiler( true ); // Spring EL 사용
        templateEngine.addDialect(new LayoutDialect(new GroupingStrategy()));

        return templateEngine;
    }

    @Bean
    @Order(value = 1)
    public ThymeleafViewResolver thymeleafViewResolver() {
        ThymeleafViewResolver viewResolver = new ThymeleafViewResolver();
        viewResolver.setTemplateEngine( templateEngine() );
        viewResolver.setCharacterEncoding("UTF-8"); // 한글 깨짐 방지
        return viewResolver;
    }

    private ITemplateResolver templateResolver() {
        SpringResourceTemplateResolver resolver = new SpringResourceTemplateResolver();
        resolver.setApplicationContext( this.applicationContext );
        resolver.setPrefix("classpath:/templates/"); // HTML 파일 위치
        resolver.setSuffix( ".html" ); // HTML 확장명 사용
        resolver.setCacheable( false ); // 캐시 사용 안함( 사용하면 html 수정시 서버 재기동 필요 )
        resolver.setTemplateMode( TemplateMode.HTML ); // HTML5 값은 비권장 됨
        resolver.setCharacterEncoding( "UTF-8" );
        return resolver;
    }

}
