package com.vcrypto.service.kucoin;

import feign.Headers;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(value = "kucoin-client", url = "https://api.kucoin.com")
public interface KucoinClient {

    @GetMapping("/api/v1/prices")
    @Headers("Content-Type: application/json")
    String getCurrencyRatesString();
}
