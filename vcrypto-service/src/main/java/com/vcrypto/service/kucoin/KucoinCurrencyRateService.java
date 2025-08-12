package com.vcrypto.service.kucoin;

import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.service.currency_rate.CurrencyRateService;
import com.vcrypto.service.util.DataConverter;
import lombok.RequiredArgsConstructor;

import java.sql.Timestamp;
import java.util.Map;
import java.util.Set;

import static com.vcrypto.common.enums.Platform.KUCOIN;

@RequiredArgsConstructor
public class KucoinCurrencyRateService implements CurrencyRateService {

    private final DataConverter dataConverter;
    private final KucoinClient kucoinClient;

    @Override
    public Set<CurrencyRateEntity> getActualCurrenciesRate(Timestamp timestamp) {
        String currencyRateString = kucoinClient.getCurrencyRatesString();
        Map<String, String> convertedJson = dataConverter.convertJsonToMap(currencyRateString, KUCOIN);
        return dataConverter.convertDataToCurrencyRateSet(convertedJson, timestamp, KUCOIN);
    }
}
