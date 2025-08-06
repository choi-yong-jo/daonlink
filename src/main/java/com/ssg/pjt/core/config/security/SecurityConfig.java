package com.ssg.pjt.core.config.security;

import com.ssg.pjt.core.config.security.cors.CorsConfig;
import com.ssg.pjt.core.config.security.jwttoken.entrypoint.CustomAuthenticationEntryPoint;
import com.ssg.pjt.core.config.security.jwttoken.filter.JwtAuthenticationFilter;
import com.ssg.pjt.core.config.security.jwttoken.provider.JwtTokenProvider;
import com.ssg.pjt.core.utils.logs.LogUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;


/**
 * SecurityConfig.java
 * Spring boot Security 관련 설정
 *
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
@Slf4j
@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    private final JwtTokenProvider cJwtTokenProvider;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        String sOperation = LogUtils.getOperation(SecurityConfig.class,"SecurityConfig");

        /**
         * authorizeHttpRequests : HTTP 요청에 대한 인가 설정을 구성하는데 사용
         * AntPathRequestMatcher : 매처를 지정하여 특정 경로나 URL 패턴에 대한 인가 규칙 설정
         * permitAll : 모든 사용자가 접근 할 수있게 허용
         */
        http
                /**
                 * CORS 설정
                 */
                .cors( cors -> cors.configurationSource( CorsConfig.corsConfigurationSource() ) )
                /**
                 * basic auth 사용하지 않음
                 */
                .httpBasic(AbstractHttpConfigurer::disable)
                /**
                 * csrf 보안 사용하지 않음
                 */
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests((authorize) -> {
                    authorize.requestMatchers( new AntPathRequestMatcher( "/" )).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher( "/favicon.ico" )).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher( "/static/**" )).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher( "/publish/**" )).permitAll();    // publisher 사용

                    authorize.requestMatchers( new AntPathRequestMatcher( "/index" )).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher( "/view/**" )).permitAll();    // BO 화면용
                    authorize.requestMatchers( new AntPathRequestMatcher( "/logout" )).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher( "/error" )).permitAll(); // error 호출

                    authorize.requestMatchers( new AntPathRequestMatcher( "/api/login/loginProc" )).permitAll(); // 로그인 처리
                    authorize.requestMatchers( new AntPathRequestMatcher( "/api/jwt/getAccessToken" )).permitAll(); // 로그인 처리

                    authorize.requestMatchers( new AntPathRequestMatcher("/api/v1.0/sample/**")).permitAll();   // Sample Api
                    authorize.requestMatchers( new AntPathRequestMatcher( "/api/if/**" )).permitAll(); // 외부 인터페이스 API 용
                    authorize.requestMatchers( new AntPathRequestMatcher( "/api/bo/**" )).permitAll(); // 내부 BO API 용

                    authorize.requestMatchers( new AntPathRequestMatcher("/api/sample/**")).permitAll();
                    authorize.requestMatchers( new AntPathRequestMatcher("/common/**")).permitAll();    // 공통

                    // Swagger 설정
                    authorize.requestMatchers(
                            "/daon/swagger-ui/**",
                            "/daon/swagger-ui.html",
                            "/daon/api-docs/**",
                            "/swagger-ui/**",
                            "/v3/api-docs/**",
                            "/swagger-resources/**"
                    ).permitAll();

                    authorize.requestMatchers("/js/**","/css/**","/images/**","/static/**","/editor/**", "/ssgTest/**").permitAll();

                    /**
                     * 20241024 넥사크로 Excel Import/Export
                     */
//                authorize.requestMatchers( new AntPathRequestMatcher( "/XExportImport" )).permitAll();

                    authorize.anyRequest().authenticated(); // 인증 필요 설정
                })
                .exceptionHandling(exception -> exception.authenticationEntryPoint( customAuthenticationEntryPoint ) )

                /**
                 * SessionCreationPolicy.IF_REQUIRED : Spirng Security가 필요시 생성 ( Default )
                 * SessionCreationPolicy.ALWAYS : Spirng Security가 항상 SESSION 생성
                 * SessionCreationPolicy.NEVER : Spirng Security가 생성 안함, 기존에 존재하면 SESSION 사용
                 * SessionCreationPolicy.STATELESS : Spirng Security가 생성 안함, 기존 것 사용 안함, JWT TOKEN방식일경우 사용
                 */
                .sessionManagement( session -> session.sessionCreationPolicy( SessionCreationPolicy.STATELESS ))
        ;

        http.addFilterBefore( new JwtAuthenticationFilter( cJwtTokenProvider ) , UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {
        return authConfig.getAuthenticationManager();
    }

    /**
     * spring security PasswordEncoder 비밀번호 암호화 설정
     * @return
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

}
