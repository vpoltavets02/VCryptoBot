package com.vcrypto.common.currency;


import com.vcrypto.common.enums.Platform;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;

@Data
@Builder
@Embeddable
@NoArgsConstructor
@AllArgsConstructor
public class CurrencyRateIdEntity implements Serializable {

    private String symbol;

    @Enumerated(EnumType.STRING)
    private Platform platform;
    private Timestamp timestamp;
}
