package com.flightapp.webflux.config;

import io.r2dbc.h2.H2ConnectionConfiguration;
import io.r2dbc.h2.H2ConnectionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.r2dbc.core.DatabaseClient;

@Configuration
public class TestDbConfig {

    @Bean
    public H2ConnectionFactory connectionFactory() {
        return new H2ConnectionFactory(
                H2ConnectionConfiguration.builder()
                        .inMemory("flightdb")
                        .username("sa")
                        .property("DB_CLOSE_DELAY", "-1")
                        .build()
        );
    }

    @Bean
    public DatabaseClient databaseClient(H2ConnectionFactory connectionFactory) {
        return DatabaseClient.create(connectionFactory);
    }
}
