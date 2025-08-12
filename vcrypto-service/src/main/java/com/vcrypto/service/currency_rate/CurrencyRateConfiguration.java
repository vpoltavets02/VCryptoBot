package com.vcrypto.service.currency_rate;

import com.vcrypto.service.binance.BinanceClient;
import com.vcrypto.service.coinbase.CoinbaseClient;
import com.vcrypto.service.kucoin.KucoinClient;
import com.vcrypto.service.util.DataConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CurrencyRateConfiguration {

    @Bean
    public CurrencyRateServiceFactory currencyRateServiceFactory(DataConverter dataConverter, BinanceClient binanceClient,
                                                                 CoinbaseClient coinbaseClient, KucoinClient kucoinClient) {
        return new CurrencyRateServiceFactory(dataConverter, binanceClient, coinbaseClient, kucoinClient);
    }
}
