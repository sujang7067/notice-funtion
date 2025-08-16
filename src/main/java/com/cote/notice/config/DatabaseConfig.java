package com.cote.notice.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaRepositories(basePackages = "com.cote.notice.store.jpa.repository")
@EnableTransactionManagement
public class DatabaseConfig {
    // JPA 및 트랜잭션 관리 설정
}