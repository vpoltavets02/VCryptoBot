package com.vcrypto.service.kucoin;

import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KucoinConfiguration {

    @Bean
    public KucoinCurrencyRateService kucoinCurrencyRateService(DataConverter dataConverter, KucoinClient kucoinClient) {
        return new KucoinCurrencyRateService(dataConverter, kucoinClient);
    }
}
