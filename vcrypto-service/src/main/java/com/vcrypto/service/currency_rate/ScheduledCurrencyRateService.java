package com.vcrypto.service.currency_rate;


import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.common.enums.Platform;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.util.HashSet;
import java.util.Set;

import static com.vcrypto.common.enums.Platform.*;


@Service
@RequiredArgsConstructor
public class ScheduledCurrencyRateService {

    private final CurrencyRateServiceFactory factory;
    private final CurrencyRateRepository currencyRateRepository;

    @Scheduled(cron = "${scheduler.cron.request-actual-rate}")
    public void getActualCurrenciesRates() {
        Set<CurrencyRateEntity> allRates = new HashSet<>();
        Timestamp currentTimestamp = new Timestamp(System.currentTimeMillis());
        allRates.addAll(saveCurrencyRatesByPlatform(currentTimestamp, BINANCE));
        allRates.addAll(saveCurrencyRatesByPlatform(currentTimestamp, COINBASE));
        allRates.addAll(saveCurrencyRatesByPlatform(currentTimestamp, KUCOIN));
        currencyRateRepository.saveAll(allRates);
    }

    private Set<CurrencyRateEntity> saveCurrencyRatesByPlatform(Timestamp timestamp, Platform platform) {
        CurrencyRateService currencyRateService = factory.getCurrencyRateService(platform);
        return currencyRateService.getActualCurrenciesRate(timestamp);
    }
}
