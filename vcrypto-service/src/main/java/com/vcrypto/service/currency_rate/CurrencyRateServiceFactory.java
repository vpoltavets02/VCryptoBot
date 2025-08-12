package com.vcrypto.service.currency_rate;

import com.vcrypto.common.enums.Platform;
import com.vcrypto.service.binance.BinanceClient;
import com.vcrypto.service.binance.BinanceCurrencyRateService;
import com.vcrypto.service.coinbase.CoinbaseClient;
import com.vcrypto.service.coinbase.CoinbaseCurrencyRateService;
import com.vcrypto.service.kucoin.KucoinClient;
import com.vcrypto.service.kucoin.KucoinCurrencyRateService;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CurrencyRateServiceFactory {

    private final DataConverter dataConverter;
    private final BinanceClient binanceClient;
    private final CoinbaseClient coinbaseClient;
    private final KucoinClient kucoinClient;

    public CurrencyRateService getCurrencyRateService(Platform platform) {
        switch (platform) {
            case BINANCE -> {
                return new BinanceCurrencyRateService(dataConverter, binanceClient);
            }
            case COINBASE -> {
                return new CoinbaseCurrencyRateService(dataConverter, coinbaseClient);
            }
            case KUCOIN -> {
                return new KucoinCurrencyRateService(dataConverter, kucoinClient);
            }
            default -> throw new RuntimeException("Unsupported platform type!");
        }
    }
}
