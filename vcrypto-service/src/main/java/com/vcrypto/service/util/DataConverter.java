package com.vcrypto.service.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vcrypto.common.binance.BinanceResponse;
import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.common.currency.CurrencyRateIdEntity;
import com.vcrypto.common.enums.Platform;
import com.vcrypto.common.currency.CurrencyRateResponse;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.*;
import java.util.stream.Collectors;

import static com.vcrypto.common.constant.TokenConstants.tokens;
import static com.vcrypto.common.enums.Platform.BINANCE;
import static com.vcrypto.common.enums.Platform.COINBASE;

@RequiredArgsConstructor
public class DataConverter {

    private final ObjectMapper mapper;

    private static final String USDT = "USDT";

    public Map<String, String> convertJsonToMap(String json, Platform platform) {
        Map<String, String> convertedJson;
        try {
            String rates = COINBASE.equals(platform) ? mapper.readTree(json).get("data").get("rates").toString()
                    : mapper.readTree(json).get("data").toString();
            TypeReference<Map<String, String>> typeReference = new TypeReference<>() {
            };
            convertedJson = mapper.readValue(rates, typeReference);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
        return convertedJson;
    }

    public Set<CurrencyRateEntity> convertDataToCurrencyRateSet(List<BinanceResponse> response, Timestamp timestamp) {
        return response.stream()
                .filter(entity -> {
                    String symbol = entity.getSymbol();
                    return symbol.contains(USDT) && tokens.contains(symbol.replace(USDT, ""));
                })
                .map(entity -> {
                    CurrencyRateIdEntity id = CurrencyRateIdEntity.builder()
                            .symbol(entity.getSymbol().replace(USDT, ""))
                            .platform(BINANCE)
                            .timestamp(timestamp)
                            .build();

                    BigDecimal price = BigDecimal.valueOf(Double.parseDouble(entity.getPrice()));
                    return CurrencyRateEntity.builder()
                            .id(id)
                            .price(price)
                            .build();
                })
                .collect(Collectors.toSet());
    }

    public Set<CurrencyRateEntity> convertDataToCurrencyRateSet(Map<String, String> convertedJson, Timestamp timestamp,
                                                                Platform platform) {
        return convertedJson.entrySet()
                .stream()
                .filter(entry -> tokens.contains(entry.getKey()))
                .map(entry -> {
                    CurrencyRateIdEntity id = CurrencyRateIdEntity.builder()
                            .symbol(entry.getKey())
                            .platform(platform)
                            .timestamp(timestamp)
                            .build();

                    BigDecimal price = BigDecimal.valueOf(Double.parseDouble(entry.getValue()));

                    if (COINBASE.equals(platform)) {
                        price = BigDecimal.valueOf(1 / price.doubleValue());
                    }

                    return CurrencyRateEntity.builder()
                            .id(id)
                            .price(price)
                            .build();
                })
                .collect(Collectors.toSet());
    }

    public Map<String, List<CurrencyRateResponse>> groupRatesBySymbol(List<CurrencyRateEntity> rates) {
        Map<String, List<CurrencyRateResponse>> groupedRates = new TreeMap<>();

        rates.forEach(entry -> {
            CurrencyRateIdEntity id = entry.getId();
            String symbol = id.getSymbol();
            CurrencyRateResponse response = CurrencyRateResponse.builder()
                    .symbol(symbol)
                    .price(entry.getPrice())
                    .platform(id.getPlatform())
                    .build();
            groupedRates.computeIfAbsent(symbol, value -> new ArrayList<>()).add(response);
        });

        return groupedRates;
    }

    public String convertUserGroupedRatesToRatesString(Map<String, List<CurrencyRateResponse>> groupedTokens) {
        return groupedTokens.entrySet()
                .stream()
                .map(entry -> {
                    String symbol = String.format("<b>%s:</b>\n", entry.getKey());
                    String values = entry.getValue()
                            .stream()
                            .map(value -> String.format("•<b>%s</b> - %f", value.getPlatform(), value.getPrice()))
                            .collect(Collectors.joining("\n"));
                    return symbol + values;
                })
                .collect(Collectors.joining("\n\n"));
    }
}
