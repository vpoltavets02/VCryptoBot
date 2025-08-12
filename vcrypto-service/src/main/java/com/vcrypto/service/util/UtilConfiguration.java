package com.vcrypto.service.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UtilConfiguration {

    @Bean
    public DataConverter dataConverter(ObjectMapper objectMapper) {
        return new DataConverter(objectMapper);
    }
}
