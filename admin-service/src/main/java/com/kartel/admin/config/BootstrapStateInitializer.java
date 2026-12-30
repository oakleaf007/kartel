
package com.kartel.admin.config;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class BootstrapStateInitializer implements ApplicationRunner {

    private final JdbcTemplate jdbcTemplate;

    public BootstrapStateInitializer(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void run(ApplicationArguments args) {

        jdbcTemplate.update("""
            INSERT INTO admin.admin_bootstrap_state (id, completed)
            VALUES (1, false)
            ON CONFLICT (id) DO NOTHING
        """);
    }
}
