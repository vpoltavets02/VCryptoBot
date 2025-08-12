package com.vcrypto.service.currency_rate;

import com.vcrypto.common.currency.CurrencyRateEntity;

import java.sql.Timestamp;
import java.util.Set;

public interface CurrencyRateService {

    Set<CurrencyRateEntity> getActualCurrenciesRate(Timestamp timestamp);
}
