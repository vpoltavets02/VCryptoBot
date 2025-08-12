package com.vcrypto.service.binance;

import com.vcrypto.common.binance.BinanceResponse;
import feign.Headers;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(value = "binance-client", url = "https://api.binance.com")
public interface BinanceClient {

    @GetMapping("/api/v3/ticker/price")
    @Headers("Content-Type: application/json")
    List<BinanceResponse> getCurrencyRatesString();
}
