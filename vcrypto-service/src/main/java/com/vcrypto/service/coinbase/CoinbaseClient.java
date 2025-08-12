package com.vcrypto.service.coinbase;

import feign.Headers;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "coinbase-client", url = "https://api.coinbase.com")
public interface CoinbaseClient {

    @GetMapping("/v2/exchange-rates?currency=USD")
    @Headers("Content-Type: application/json")
    String getCurrencyRatesString();
}
