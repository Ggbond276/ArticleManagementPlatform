package com.pigge.articlemanagementplatform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pigge.articlemanagementplatform.mapper")
public class ArticleManagementPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(ArticleManagementPlatformApplication.class, args);
    }

}
