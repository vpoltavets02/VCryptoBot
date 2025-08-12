package com.vcrypto.service.analyser;

import com.vcrypto.service.currency_rate.CurrencyRateRepository;
import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnalyserConfiguration {

    @Bean
    public DataAnalyser dataAnalyser(DataConverter dataConverter, CurrencyRateRepository currencyRateRepository) {
        return new DataAnalyser(dataConverter, currencyRateRepository);
    }
}
