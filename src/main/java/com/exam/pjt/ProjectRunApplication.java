package com.exam.pjt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

/**
 * exclude = { DataSourceAutoConfiguration.class } : DataSourceAutoConfiguration 제외 (DB를 사용안한다는 의미)
 */
@SpringBootApplication( exclude = { DataSourceAutoConfiguration.class })
public class ProjectRunApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProjectRunApplication.class, args);
    }

}
