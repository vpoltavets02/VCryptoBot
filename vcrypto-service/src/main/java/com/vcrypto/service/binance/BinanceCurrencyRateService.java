package com.vcrypto.service.binance;

import com.vcrypto.common.binance.BinanceResponse;
import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.service.currency_rate.CurrencyRateService;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;

import java.sql.Timestamp;
import java.util.List;
import java.util.Set;

@RequiredArgsConstructor
public class BinanceCurrencyRateService implements CurrencyRateService {

    private final DataConverter dataConverter;
    private final BinanceClient binanceClient;

    @Override
    public Set<CurrencyRateEntity> getActualCurrenciesRate(Timestamp timestamp) {
        List<BinanceResponse> response = binanceClient.getCurrencyRatesString();
        return dataConverter.convertDataToCurrencyRateSet(response, timestamp);
    }
}
