package com.vcrypto.service.coinbase;

import com.vcrypto.common.currency.CurrencyRateEntity;

import com.vcrypto.service.currency_rate.CurrencyRateService;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;

import java.sql.Timestamp;
import java.util.Map;
import java.util.Set;

import static com.vcrypto.common.enums.Platform.COINBASE;

@RequiredArgsConstructor
public class CoinbaseCurrencyRateService implements CurrencyRateService {

    private final DataConverter dataConverter;
    private final CoinbaseClient coinbaseClient;


    @Override
    public Set<CurrencyRateEntity> getActualCurrenciesRate(Timestamp timestamp) {
        String currencyRateString = coinbaseClient.getCurrencyRatesString();
        Map<String, String> convertedJson = dataConverter.convertJsonToMap(currencyRateString, COINBASE);
        return dataConverter.convertDataToCurrencyRateSet(convertedJson, timestamp, COINBASE);
    }
}
