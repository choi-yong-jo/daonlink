package com.daon.pjt.core.config.jdbc.jasypt;

import org.jasypt.encryption.StringEncryptor;
import org.jasypt.encryption.pbe.PooledPBEStringEncryptor;
import org.jasypt.encryption.pbe.config.SimpleStringPBEConfig;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.daon.pjt.core.config.ConstructorProperties;
import com.daon.pjt.core.utils.logs.LogUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Jasypt 설정 파일
 * Jasypt(Java Simplified Encryption)는 자신의 프로젝트(Java 어플리케이션)에서
 * 설정 파일의 속성 값들을 암호화, 복호화할 수 있는 라이브러리라고 볼 수 있다.
 */
@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties( value={ConstructorProperties.class} )
public class JasyptConfig {

    private final ConstructorProperties cConstructorProperties;

    /**
     * Jasypt 암호화 처리
     * @return 암호화된 값
     */
    @Bean( name = "jasyptStringEncryptor" )
    public StringEncryptor stringEncryptor()
    {
        String sOperation = LogUtils.getOperation(JasyptConfig.class, "stringEncryptor");

        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();

        // Jsaypt 암복호화키값
        String sJsayptPassKey = cConstructorProperties.getJsayptPassKey();

        config.setPassword( sJsayptPassKey ); // 암호화키
        config.setAlgorithm("PBEWITHHMACSHA512ANDAES_256"); // 알고리즘
        config.setKeyObtentionIterations("1000"); // 반복할 해싱 회수
        config.setPoolSize("1"); // 인스턴스 pool
        config.setProviderName( "SunJCE" );
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator"); // salt 생성 클래스
        config.setIvGeneratorClassName("org.jasypt.iv.RandomIvGenerator");
        config.setStringOutputType("base64"); //인코딩 방식
        encryptor.setConfig(config);
        return encryptor;

    }

    /**
     * jasypt 문자 암호화 처리
     * @param pStr
     * @return
     */
    public static String jasyptEncrypt( String pStr )
    {
        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();

        config.setPassword( "j09121j209js9dqoaps90" ); // 암호화키
        config.setAlgorithm("PBEWITHHMACSHA512ANDAES_256"); // 알고리즘
        config.setKeyObtentionIterations("1000"); // 반복할 해싱 회수
        config.setPoolSize("1"); // 인스턴스 pool
        config.setProviderName( "SunJCE" );
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator"); // salt 생성 클래스
        config.setIvGeneratorClassName("org.jasypt.iv.RandomIvGenerator");
        config.setStringOutputType("base64"); //인코딩 방식
        encryptor.setConfig(config);

        String encryptedText = encryptor.encrypt( pStr );
        String decryptedText = encryptor.decrypt(encryptedText);

        log.info( "Enc: "+encryptedText+" || Dec: "+decryptedText );

        return encryptedText;
    }

    /**
     * jasypt 문자 복호화 처리
     * @param pStr
     * @return
     */
    public static String jasyptDecrypt( String pStr )
    {

        PooledPBEStringEncryptor encryptor = new PooledPBEStringEncryptor();
        SimpleStringPBEConfig config = new SimpleStringPBEConfig();

        config.setPassword( "j09121j209js9dqoaps90" ); // 암호화키
        config.setAlgorithm("PBEWITHHMACSHA512ANDAES_256"); // 알고리즘
        config.setKeyObtentionIterations("1000"); // 반복할 해싱 회수
        config.setPoolSize("1"); // 인스턴스 pool
        config.setProviderName( "SunJCE" );
        config.setSaltGeneratorClassName("org.jasypt.salt.RandomSaltGenerator"); // salt 생성 클래스
        config.setIvGeneratorClassName("org.jasypt.iv.RandomIvGenerator");
        config.setStringOutputType("base64"); //인코딩 방식
        encryptor.setConfig(config);

        String decryptedText = encryptor.decrypt(pStr);
        log.info( "Dec: "+decryptedText );
        return decryptedText;
    }

//    public static void main(String[] args) {
//        jasyptEncrypt("net.sf.log4jdbc.sql.jdbcapi.DriverSpy");
//        jasyptEncrypt("jdbc:log4jdbc:postgresql://172.30.1.76:5432/daon");
//        jasyptEncrypt("daon");
//        jasyptEncrypt("daon");
//    }

    public static void main(String[] args) {
        jasyptEncrypt("net.sf.log4jdbc.sql.jdbcapi.DriverSpy");
        jasyptEncrypt("jdbc:log4jdbc:postgresql://localhost:5432/dev_iot?currentSchema=sample");
        jasyptEncrypt("postgres");
        jasyptEncrypt("1207");
    }


}
