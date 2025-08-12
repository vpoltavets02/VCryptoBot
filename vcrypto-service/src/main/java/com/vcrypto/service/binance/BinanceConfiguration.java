package com.vcrypto.service.binance;

import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BinanceConfiguration {

    @Bean
    public BinanceCurrencyRateService binanceCurrencyRateService(DataConverter dataConverter, BinanceClient binanceClient) {
        return new BinanceCurrencyRateService(dataConverter, binanceClient);
    }
}
