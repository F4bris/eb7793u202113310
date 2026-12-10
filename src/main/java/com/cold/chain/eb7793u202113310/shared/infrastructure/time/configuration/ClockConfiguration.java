package com.cold.chain.eb7793u202113310.shared.infrastructure.time.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;

@Configuration
public class ClockConfiguration {

    @Bean
    public Clock applicationClock() {
        return Clock.system(LIMA);
    }
}
