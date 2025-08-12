package com.vcrypto.common.currency;

import com.vcrypto.common.enums.Platform;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class CurrencyRateResponse {

    private String symbol;
    private Platform platform;
    private BigDecimal price;
}
