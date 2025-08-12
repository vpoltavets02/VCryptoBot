package com.vcrypto.service.currency_rate;

import com.vcrypto.common.currency.CurrencyRateEntity;
import com.vcrypto.common.currency.CurrencyRateIdEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CurrencyRateRepository extends JpaRepository<CurrencyRateEntity, CurrencyRateIdEntity> {

    @Query (value = "SELECT * FROM currency_rate ORDER BY timestamp DESC LIMIT 300", nativeQuery = true)
    List<CurrencyRateEntity> getActualRates();

    @Query (value = "SELECT * " +
            "FROM currency_rate " +
            "WHERE timestamp >= (current_date::text || ' 00:00:00')::timestamp " +
            "AND timestamp <= (current_date::text || ' 23:59:59')::timestamp " +
            "AND platform = :platformName " +
            "ORDER BY timestamp, symbol", nativeQuery = true)
    List<CurrencyRateEntity> getDayInfoByPlatform(@Param("platformName") String platformName);
}
