package com.finance.tracker.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@Configuration
@EnableJpaAuditing  // Для автоматического заполнения дат
@EnableJpaRepositories(basePackages = "com.finance.tracker.repository")
@EnableTransactionManagement
public class DatabaseConfig {
}
