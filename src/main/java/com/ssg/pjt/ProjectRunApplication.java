package com.ssg.pjt;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * exclude = { DataSourceAutoConfiguration.class } : DataSourceAutoConfiguration 제외 (DB를 사용안한다는 의미)      2
 * 999
 * exclude = { DataSourceAutoConfiguration.class } : DataSourceAutoConfiguration 제외 (DB를 사용안한다는 의미) 333
 */
@SpringBootApplication
public class ProjectRunApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectRunApplication.class, args);
    }

}
