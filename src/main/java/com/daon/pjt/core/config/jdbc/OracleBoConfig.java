package com.daon.pjt.core.config.jdbc;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import lombok.extern.slf4j.Slf4j;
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

import javax.sql.DataSource;

@Slf4j
//@Configuration
//@MapperScan(basePackages = {"com.ssg.pjt.**.mapper"}, sqlSessionFactoryRef = "jdbcOracleBoSessionFactory")
public class OracleBoConfig {

    @Bean(name = "jdbcOracleBoConfig")
    @ConfigurationProperties(prefix = "spring.multi-datasources.oracle-bo" )
    public HikariConfig hikariConfig()
    {
        return new HikariConfig();
    }

    /**
     * Creates and configures a {@link DataSource} bean for managing connections to the Oracle BO database.
     *
     * @param pHikariConfig the HikariCP configuration object used to initialize the datasource.
     * @return a {@link DataSource} instance configured using the provided HikariCP configuration.
     * @throws Exception if there is an error during the creation of the datasource.
     */
    @Bean(name = "jdbcOracleBoDatasources")
    public DataSource getDataSource( @Qualifier(value = "jdbcOracleBoConfig") HikariConfig pHikariConfig ) throws Exception
    {
        return new HikariDataSource( pHikariConfig );
    }

    /**
     * Creates and configures a {@link SqlSessionFactory} bean for managing MyBatis SQL sessions
     * with the Oracle BO database. It sets the data source, MyBatis configuration, and mapper
     * locations, and also configures the transaction factory.
     *
     * @param cDataSource the {@link DataSource} used for database connections.
     * @return a configured {@link SqlSessionFactory} instance.
     * @throws Exception if there is an error during the creation or configuration of the session factory.
     */
    @Bean(name = "jdbcOracleBoSessionFactory")
    public SqlSessionFactory sqlSessionFactory( @Qualifier(value = "jdbcOracleBoDatasources") final DataSource cDataSource ) throws Exception
    {
        SqlSessionFactoryBean cSqlSessionFactoryBean = new SqlSessionFactoryBean();
        cSqlSessionFactoryBean.setDataSource( cDataSource );

        PathMatchingResourcePatternResolver cResolver = new PathMatchingResourcePatternResolver();

        cSqlSessionFactoryBean.setConfigLocation( cResolver.getResource( "classpath:/mybatis/config/oracle-mybatis-config.xml" ) );
        cSqlSessionFactoryBean.setMapperLocations( cResolver.getResources( "classpath:/mybatis/oracle/bo/mapper/**/*.xml" ) );

        TransactionFactory cTransactionFactory = new JdbcTransactionFactory();
        cTransactionFactory.newTransaction(cDataSource, null, true);

        cSqlSessionFactoryBean.setTransactionFactory(cTransactionFactory);

        return cSqlSessionFactoryBean.getObject();
    }
}