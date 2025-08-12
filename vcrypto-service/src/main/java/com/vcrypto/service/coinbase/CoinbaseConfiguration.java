package com.vcrypto.service.coinbase;

import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CoinbaseConfiguration {

    @Bean
    public CoinbaseCurrencyRateService coinbaseCurrencyRateService(DataConverter dataConverter, CoinbaseClient coinbaseClient) {
        return new CoinbaseCurrencyRateService(dataConverter, coinbaseClient);
    }
}
