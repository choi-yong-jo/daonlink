package com.daon.pjt.core.config.jdbc;

import javax.sql.DataSource;

import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.transaction.TransactionFactory;
import org.apache.ibatis.transaction.jdbc.JdbcTransactionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.extern.slf4j.Slf4j;

@Slf4j
//@Configuration
//@MapperScan(basePackages = {"com.exam.pjt.biz.jdbc.oracle.mapper"}, sqlSessionFactoryRef = "jdbcOracleGiftUserSessionFactory")
public class OracleGiftUserConfig {

//    @Bean(name = "jdbcOracleGiftUserConfig")
    @ConfigurationProperties(prefix = "spring.multi-datasources.oracle-gift-user" )
    public HikariConfig hikariConfig()
    {
        return new HikariConfig();
    }

//    @Bean(name = "jdbcOracleGiftUserDatasources")
    public DataSource getDataSource( @Qualifier(value = "jdbcOracleGiftUserConfig") HikariConfig pHikariConfig ) throws Exception
    {
        return new HikariDataSource( pHikariConfig );
    }


//    @Bean(name = "jdbcOracleGiftUserSessionFactory")
    public SqlSessionFactory sqlSessionFactory( @Qualifier(value = "jdbcOracleGiftUserDatasources") final DataSource cDataSource ) throws Exception
    {
        SqlSessionFactoryBean cSqlSessionFactoryBean = new SqlSessionFactoryBean();
        cSqlSessionFactoryBean.setDataSource( cDataSource );

        PathMatchingResourcePatternResolver cResolver = new PathMatchingResourcePatternResolver();

        cSqlSessionFactoryBean.setConfigLocation( cResolver.getResource( "classpath:/mybatis/config/oracle-mybatis-config.xml" ) );
        cSqlSessionFactoryBean.setMapperLocations( cResolver.getResources( "classpath:/mybatis/oracle/giftuser/mapper/*.xml" ) );

        TransactionFactory cTransactionFactory = new JdbcTransactionFactory();
        cTransactionFactory.newTransaction(cDataSource, null, true);

        cSqlSessionFactoryBean.setTransactionFactory(cTransactionFactory);

        return cSqlSessionFactoryBean.getObject();
    }
}
