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
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
// @MapperScan(basePackages = {"com.ssg.pjt.biz.jdbc.postgresql.mapper"}, sqlSessionFactoryRef = "jdbcPostgresqlSessionFactory")
@MapperScan(basePackages = {"com.daon.pjt.**.mapper"}, sqlSessionFactoryRef = "jdbcPostgresqlSessionFactory")

public class PostgreSqlConfig {

    @Primary
    @Bean(name = "jdbcPostgreSqlConfig")
    @ConfigurationProperties(prefix = "spring.multi-datasources.postgre-sql" )
    public HikariConfig hikariConfig()
    {
        return new HikariConfig();
    }

    @Bean(name = "jdbcPostgreSqlDatasources")
    public DataSource getDataSource( @Qualifier(value = "jdbcPostgreSqlConfig") HikariConfig pHikariConfig ) throws Exception
    {
        return new HikariDataSource( pHikariConfig );
    }


    @Bean(name = "jdbcPostgresqlSessionFactory")
    public SqlSessionFactory sqlSessionFactory( @Qualifier(value = "jdbcPostgreSqlDatasources") final DataSource cDataSource ) throws Exception
    {
        SqlSessionFactoryBean cSqlSessionFactoryBean = new SqlSessionFactoryBean();
        cSqlSessionFactoryBean.setDataSource( cDataSource );

        PathMatchingResourcePatternResolver cResolver = new PathMatchingResourcePatternResolver();

        cSqlSessionFactoryBean.setConfigLocation( cResolver.getResource( "classpath:/mybatis/config/mybatis-config.xml" ) );
        cSqlSessionFactoryBean.setMapperLocations( cResolver.getResources( "classpath:/mybatis/postgreSql/mapper/**/*.xml" ) );

        TransactionFactory cTransactionFactory = new JdbcTransactionFactory();
        cTransactionFactory.newTransaction(cDataSource, null, true);

        // 트렌젝션 공통 관리
        cSqlSessionFactoryBean.setTransactionFactory(cTransactionFactory);

        return cSqlSessionFactoryBean.getObject();
    }
}


